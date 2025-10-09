package fr.madu59.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fr.madu59.SkyblockOptimizerClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;

@Mixin(ParticleManager.class)
public class HideParticlesMixin {
    @Inject(at = @At("HEAD"), method = "addParticle", cancellable = true)
    private void onAddParticle(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ, CallbackInfoReturnable<Particle> info) {
        if (Boolean.TRUE.equals(fr.madu59.config.SettingsManager.ENABLE_HIDING_AFK_PLAYERS.getValue())) {
            if(Math.abs(x - SkyblockOptimizerClient.spawnPos.getX() - 0.43) < 0.05 && Math.abs(z - SkyblockOptimizerClient.spawnPos.getZ() - 0.94) < 0.05) {
                info.setReturnValue(null);
            }
        }
    }
}
