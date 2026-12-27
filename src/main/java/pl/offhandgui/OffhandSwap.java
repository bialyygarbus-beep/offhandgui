package pl.offhandgui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class OffhandSwap {
    private OffhandSwap() {}

    /** Zamienia przedmioty w rekach tym samym pakietem, ktorego uzywa gra bez GUI. */
    public static boolean swap() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || player.isSpectator() || client.getNetworkHandler() == null) {
            return false;
        }
        client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));

        // Przy otwartym pojemniku serwer synchronizuje druga reke dopiero po zamknieciu okna,
        // dlatego pokazujemy zamiane od razu po stronie klienta.
        ItemStack main = player.getStackInHand(Hand.MAIN_HAND);
        ItemStack off = player.getStackInHand(Hand.OFF_HAND);
        player.setStackInHand(Hand.MAIN_HAND, off);
        player.setStackInHand(Hand.OFF_HAND, main);
        return true;
    }
}
