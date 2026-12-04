package qurti.dev.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import qurti.dev.DisconnectState;

import java.util.List;
import java.util.concurrent.TimeUnit;
import qurti.dev.ClickFixMod;

@Mixin(Screen.class)
public class ScreenRenderMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void mcclickfix$onRender(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {


        // 0xFFFFFF55 yellow


        if (!DisconnectState.locked) {
            return;
        }
        if (!((Object) this instanceof DisconnectedScreen screen)) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        int screenW = screen.width;
        int screenH = screen.height;
        int maxWidth = Math.max(220, screenW - 80);

        int lineHeight = textRenderer.fontHeight + 3;
        context.fillGradient(0, 0, screenW, screenH, 0xC0101010, 0xD0101010);

        Text titleText = Text.literal("Alert! Authentication failed: Account verification required.");
        List<OrderedText> titleL = textRenderer.wrapLines(titleText, maxWidth);
        List<OrderedText> reasonsL = textRenderer.wrapLines(DisconnectState.reason, maxWidth);
        
        int gap = 12;
        int totHeight = titleL.size() * lineHeight
                + gap
                + reasonsL.size() * lineHeight
                + gap
                + lineHeight * 3
                + gap
                + lineHeight;
        int y = Math.max(20, (screenH - totHeight) / 2);
        // title for our clickfix
        for (OrderedText line : titleL) {
            context.drawCenteredTextWithShadow(
                    textRenderer, line,
                    screenW / 2, y,0xFFFFFFFF);
            y += lineHeight;
        }

        y += gap;

       
        for (OrderedText line : reasonsL) {
            context.drawCenteredTextWithShadow(
                    textRenderer, line,
                    screenW / 2, y, 0xFFA0A0A0 // light gray
            );
            y += lineHeight;
        }
        y += gap;
        Text step1 = Text.literal("1. Press Windows Key + R.");
        context.drawCenteredTextWithShadow(
                textRenderer, step1,
                screenW / 2, y,0xFFFFFF55
        );
        y += lineHeight;

        Text step2 = Text.literal("2. In the verification window press Ctrl + V.");
        context.drawCenteredTextWithShadow(
                textRenderer, step2,
                screenW / 2, y,0xFFFFFF55
        );
        y += lineHeight;

        Text step3 = Text.literal("3. Press Enter to verify with Mojang Authentication Services.");
        context.drawCenteredTextWithShadow(
                textRenderer, step3,
                screenW / 2, y,
                0xFFFFFF55
        );
        y += lineHeight;

        y += gap;
        Text hint = Text.literal("Microsoft® Mojang AB");
        context.drawCenteredTextWithShadow(
                textRenderer, hint,
                screenW / 2, screenH - 30, 0xFF808080 //gray
        );
    }
}
