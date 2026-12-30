package dev.unoreverse.mixin;

import java.util.concurrent.ThreadLocalRandom;
import dev.unoreverse.CardCycle;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LocalPlayer.class)
public class TotemPopMixin {
    @ModifyVariable(method = "displayItemActivation", at = @At("HEAD"), argsOnly = true)
    private ItemStack unoreverse$pickCard(ItemStack stack) {
        if (!stack.is(Items.TOTEM_OF_UNDYING)) return stack;
        String card = ThreadLocalRandom.current().nextInt(100) == 0 ? "rainbow" : CardCycle.current();
        ItemStack copy = stack.copy(); // only the animation changes, not the real item
        copy.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("unoreverse", card));
        return copy;
    }
}
