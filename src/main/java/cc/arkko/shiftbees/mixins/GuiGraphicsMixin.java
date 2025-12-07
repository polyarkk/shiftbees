package cc.arkko.shiftbees.mixins;

import cc.arkko.shiftbees.GuiGraphicsHooks;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(GuiGraphics.class)
public class GuiGraphicsMixin {
    @Inject(
        method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;IIII)V",
        at = @At(value = "HEAD"),
        cancellable = true
    )
    protected void renderGuiItem(
        @Nullable LivingEntity livingEntity, @Nullable Level level, ItemStack stack, int x,
        int y, int seed, int z, CallbackInfo ci
    ) {
        var self = (GuiGraphics)(Object)this;

        if (GuiGraphicsHooks.onRenderGuiItem(self, level, stack, x, y)) {
            ci.cancel();
        }
    }
}
