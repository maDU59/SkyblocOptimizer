package fr.madu59;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.fabricmc.api.ClientModInitializer;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;


public class SkyblockOptimizerClient implements ClientModInitializer {

	public static Optional<String> location = Optional.ofNullable("unknown");
	private static final MinecraftClient CLIENT = MinecraftClient.getInstance();
	public static BlockPos spawnPos = new BlockPos(0, 99999, 0);
	public static float spawnYaw = 0;
	public static List<Integer> hiddenPlayers = new ArrayList<>();

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		subscribeToPacketEvent();
		registerPacketHandler();

		System.out.println("Skyblock Optimizer Client Initialized");
	}

	public void subscribeToPacketEvent() {
		HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket.class);
	}

	public void registerPacketHandler() {
        HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket.class, packet -> {
            location = packet.getMode();
			onLocationChange(location.orElse("unknown"));
        });
    }

	public void onLocationChange(String newLocation) {
		spawnPos = CLIENT.player.getBlockPos();
		spawnYaw = CLIENT.player.getYaw();

		System.out.println("Location changed to: " + newLocation);
		System.out.println("Position: " + spawnPos);
		System.out.println("View direction: " + spawnYaw);
	}
}