package cc.arkko.shiftbees;

import cy.jdkdigital.productivebees.client.render.ingredient.BeeRenderer;
import cy.jdkdigital.productivebees.common.crafting.ingredient.BeeIngredient;
import cy.jdkdigital.productivebees.common.crafting.ingredient.BeeIngredientFactory;
import cy.jdkdigital.productivebees.common.item.BeeCage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public class GuiGraphicsHooks {
    private static final ThreadLocal<ItemStack> OVERRIDING_FOR = new ThreadLocal<>();

    private GuiGraphicsHooks() { }

    public static boolean onRenderGuiItem(
        GuiGraphics guiGraphics, @Nullable Level level, ItemStack stack, int x, int y
    ) {
        var minecraft = Minecraft.getInstance();

        if (stack.getItem() instanceof BeeCage) {
            if (OVERRIDING_FOR.get() == stack) {
                return false; // Don't allow recursive model replacements
            }

            boolean shiftHeld = Screen.hasShiftDown();

            if (shiftHeld && level != null) {
                String beeType = BeeCage.getBeeType(stack);

                if (beeType == null) {
                    return false;
                }

                BeeIngredient ingredient = BeeIngredientFactory.getIngredient(beeType).get();

                OVERRIDING_FOR.set(stack);

                try {
                    BeeRenderer.render(guiGraphics, x, y, ingredient, minecraft);
                } finally {
                    OVERRIDING_FOR.remove();
                }

                return true;
            }
        }

        return false;
    }
}
