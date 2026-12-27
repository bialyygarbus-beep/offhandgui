package pl.offhandgui.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.offhandgui.OffhandSwap;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
    @Shadow protected Slot focusedSlot;
    @Shadow @Final protected ScreenHandler handler;

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void offhandgui$swap(int keyCode, int scanCode, int modifiers,
                                 CallbackInfoReturnable<Boolean> cir) {
        if (!MinecraftClient.getInstance().options.swapHandsKey.matchesKey(keyCode, scanCode)) {
            return;
        }
        // Kursor nad slotem: zostawiamy zwykle zachowanie gry (slot <-> druga reka).
        if (focusedSlot != null && handler.getCursorStack().isEmpty()) {
            return;
        }
        if (OffhandSwap.swap()) {
            cir.setReturnValue(true);
        }
    }
}
