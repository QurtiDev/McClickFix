package qurti.dev.mixin;

import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Window.class)
public class WindowCloseMixin {

    @Inject(
            method = "shouldClose", at = @At("HEAD"), cancellable = true
    )


    /* always tell minecraft the user is not trying to close
    killing via task manager or similar will still work
     */
    private void heh$noWindowClose(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}