package fr.madu59.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fr.madu59.SkyblockOptimizerClient;

import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;

@Mixin(Entity.class)
public class PreventIntercationMixin {

    @Shadow private int id;

    @Inject(at = @At("HEAD"), method = "getBoundingBox", cancellable = true)
    private void onGetBoundingBox(CallbackInfoReturnable<Box> info) {
        if(SkyblockOptimizerClient.hiddenPlayers.contains(id)) {
            info.setReturnValue(new Box(0,0,0,0,0,0));
        }
    }
}