package example.localmomentum;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class LocalMomentumClient implements ClientModInitializer {
    private static final double MAX_MULTIPLIER = 1000.0;
    private static final double INCREASE_PER_TICK = 0.01;

    private double multiplier = 1.0;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(Minecraft client) {
        // Only run in an integrated single-player world.
        if (client.getSingleplayerServer() == null || client.player == null) {
            multiplier = 1.0;
            return;
        }

        double nextMultiplier =
            Math.min(MAX_MULTIPLIER, multiplier + INCREASE_PER_TICK);
        double scale = nextMultiplier / multiplier;
        multiplier = nextMultiplier;

        Vec3 velocity = client.player.getDeltaMovement();
        client.player.setDeltaMovement(
            new Vec3(velocity.x * scale, velocity.y, velocity.z * scale)
        );
    }
}
