package fr.madu59.mixin.client;

import java.util.function.Predicate;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fr.madu59.SkyblockOptimizerClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@Mixin(GameRenderer.class)
public abstract class NoPlayerRaycastMixin {


    @Inject(
        method = "findCrosshairTarget", // the method that updates crosshairTarget
        at = @At("HEAD"),
        cancellable = true
    )
    private HitResult findCrosshairTarget(Entity camera, double blockInteractionRange, double entityInteractionRange, float tickProgress, CallbackInfo info) {
        double d = Math.max(blockInteractionRange, entityInteractionRange);
        double e = MathHelper.square(d);
        Vec3d vec3d = camera.getCameraPosVec(tickProgress);
        HitResult hitResult = camera.raycast(d, tickProgress, false);
        double f = hitResult.getPos().squaredDistanceTo(vec3d);
        if (hitResult.getType() != Type.MISS) {
            e = f;
            d = Math.sqrt(f);
        }

        Predicate<Entity> customPredicate = entity -> {
            if (entity instanceof PlayerEntity && SkyblockOptimizerClient.hiddenPlayers.contains(entity.getId())) {
                return false;
            }
            return EntityPredicates.CAN_HIT.test(entity);
        };

        Vec3d vec3d2 = camera.getRotationVec(tickProgress);
        Vec3d vec3d3 = vec3d.add(vec3d2.x * d, vec3d2.y * d, vec3d2.z * d);
        Box box = camera.getBoundingBox().stretch(vec3d2.multiply(d)).expand(1.0, 1.0, 1.0);
        EntityHitResult entityHitResult = ProjectileUtil.raycast(camera, vec3d, vec3d3, box, customPredicate, e);
        return entityHitResult != null && entityHitResult.getPos().squaredDistanceTo(vec3d) < f ? GameRendererAccessor.callEnsureTargetInRange(entityHitResult, vec3d, entityInteractionRange) : GameRendererAccessor.callEnsureTargetInRange(hitResult, vec3d, blockInteractionRange);
   }
}