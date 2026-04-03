package net.yukulab.herdtranslate.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Player.class)
public abstract class MixinPlayer {
    @Shadow
    public abstract void sendOverlayMessage(Component message);

    @Redirect(
            method = "getCommandedBlocks",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;sendOverlayMessage(Lnet/minecraft/network/chat/Component;)V")
    )
    private void redirectOverlayMessage(Player instance, Component message) {
        sendOverlayMessage(Component.translatable("message.herdtranslate.selected_group.no_blocks_in_area"));
    }
}
