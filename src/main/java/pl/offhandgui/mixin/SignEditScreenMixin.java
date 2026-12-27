package pl.offhandgui.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.util.SelectionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.offhandgui.OffhandSwap;

@Mixin(AbstractSignEditScreen.class)
public abstract class SignEditScreenMixin {
    @Shadow private SelectionManager selectionManager;

    @Unique private boolean offhandgui$swallowChar;

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void offhandgui$swap(int keyCode, int scanCode, int modifiers,
                                 CallbackInfoReturnable<Boolean> cir) {
        offhandgui$swallowChar = false;
        if (!MinecraftClient.getInstance().options.swapHandsKey.matchesKey(keyCode, scanCode)) {
            return;
        }
        // Shift+F: zwykle wpisanie "F". Alt: bez zmian.
        if (Screen.hasShiftDown() && !Screen.hasControlDown()) {
            return;
        }
        if (Screen.hasAltDown()) {
            return;
        }
        // Ctrl+F: wpisanie malego "f" (dla domyslnego klawisza F).
        if (Screen.hasControlDown()) {
            if (keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_F) {
                selectionManager.insert(Screen.hasShiftDown() ? "F" : "f");
                cir.setReturnValue(true);
            }
            return;
        }
        if (OffhandSwap.swap()) {
            offhandgui$swallowChar = true;
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "charTyped", at = @At("HEAD"), cancellable = true)
    private void offhandgui$swallow(char chr, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (offhandgui$swallowChar) {
            offhandgui$swallowChar = false;
            cir.setReturnValue(true);
        }
    }
}
