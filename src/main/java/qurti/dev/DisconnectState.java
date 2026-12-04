package qurti.dev;

import net.minecraft.text.Text;

public final class DisconnectState {
    private DisconnectState() {}

    public static boolean locked = false;
    public static Text reason = Text.empty();
    public static String payload = "";
}