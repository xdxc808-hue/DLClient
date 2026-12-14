Package com.dlm.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticlesMode;

public final class ParticleToggle {
    private static ParticlesMode previousMode = null;
    private static boolean minimal = false;

    private ParticleToggle() {}

    public static void toggle(MinecraftClient client) {
        if (client.options == null) return;

        if (!minimal) {
            previousMode = client.options.getParticles().getValue();
            client.options.getParticles().setValue(ParticlesMode.MINIMAL);
            minimal = true;
        } else {
            ParticlesMode restore = previousMode != null ? previousMode : ParticlesMode.ALL;
            client.options.getParticles().setValue(restore);
            minimal = false;
            previousMode = null;
        }

        client.options.write();
    }
}
