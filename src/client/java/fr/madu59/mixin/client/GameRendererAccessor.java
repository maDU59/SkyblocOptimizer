package fr.madu59.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
    @Invoker("ensureTargetInRange")
    static HitResult callEnsureTargetInRange(HitResult hitResult, Vec3d cameraPos, double interactionRange){
        throw new AssertionError(); // body is replaced by Mixin
    }
}