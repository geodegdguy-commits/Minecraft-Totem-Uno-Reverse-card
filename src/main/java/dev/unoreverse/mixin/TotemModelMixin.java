package dev.unoreverse.mixin;

import dev.unoreverse.CardCycle;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Swaps the totem's model in code, so resource packs cannot replace it.
@Mixin(ItemModelResolver.class)
public class TotemModelMixin {
    @ModifyVariable(method = "appendItemLayers", at = @At("STORE"), require = 0)
    private Identifier unoreverse$useCard(Identifier id) {
        if (id != null && id.toString().equals("minecraft:totem_of_undying")) {
            return Identifier.fromNamespaceAndPath("unoreverse", CardCycle.current());
        }
        return id;
    }
}
