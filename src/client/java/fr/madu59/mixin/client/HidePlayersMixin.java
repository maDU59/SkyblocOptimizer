package fr.madu59.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fr.madu59.SkyblockOptimizer;
import fr.madu59.SkyblockOptimizerClient;
import fr.madu59.config.SettingsManager;

@Mixin(EntityRenderer.class)
public class HidePlayersMixin<T extends Entity> {
	@Inject(at = @At("HEAD"), method = "shouldRender", cancellable = true)
	private void render(T entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> info) {
		if (Boolean.TRUE.equals(SettingsManager.ENABLE_HIDING_AFK_PLAYERS.getValue())){
			if (entity instanceof PlayerEntity player) {
				if(player.getBlockPos().equals(SkyblockOptimizerClient.spawnPos) && player.getPitch() == 0 && player != MinecraftClient.getInstance().player) {
					SkyblockOptimizer.LOGGER.info("Hiding player with Player ID: {}", player.getId());
					info.setReturnValue(false);
					if(!SkyblockOptimizerClient.hiddenPlayers.contains(player.getId())) SkyblockOptimizerClient.hiddenPlayers.add(player.getId());
				}
				else{
					if(SkyblockOptimizerClient.hiddenPlayers.contains(player.getId())) SkyblockOptimizerClient.hiddenPlayers.remove((Integer) player.getId());
				}
			}
			else if(entity instanceof ArmorStandEntity armorStand){
				int id = armorStand.getId();
				if(armorStand.getName().getString().startsWith("[Lv") || armorStand.getName() == null || armorStand.getName().getString().equals("Armor Stand")){
					if(MinecraftClient.getInstance().world.getEntityById(id-2) instanceof PlayerEntity player){
						if(SkyblockOptimizerClient.hiddenPlayers.contains(player.getId())) {
							info.setReturnValue(false);
						}
					}
					else if(MinecraftClient.getInstance().world.getEntityById(id-1) instanceof PlayerEntity player){
						if(SkyblockOptimizerClient.hiddenPlayers.contains(player.getId())) {
							info.setReturnValue(false);
						}
					}
					else if(MinecraftClient.getInstance().world.getEntityById(id-3) instanceof PlayerEntity player){
						if(SkyblockOptimizerClient.hiddenPlayers.contains(player.getId())) {
							info.setReturnValue(false);
						}
					}
				}
			}
		}
		else{
			SkyblockOptimizerClient.hiddenPlayers.clear();
		}
	}
}