package furnace.timer.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AbstractFurnaceScreen.class)
abstract class AbstractFurnaceScreenMixin extends AbstractContainerScreen<AbstractFurnaceMenu> {



	public AbstractFurnaceScreenMixin(AbstractFurnaceMenu menu, Inventory inventory, Component title) {
		super(menu, inventory, title);
	}

	@Inject(method = "extractBackground", at = @At("TAIL"))
	private void drawSmeltTimer(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		int current = this.getMenu().data.get(2);
		int total = this.getMenu().data.get(3);
		int remaining = total - current;
		String time = String.format("%d:%02d", (remaining + 19) / 1200, (remaining + 19) / 20 % 60);
		graphics.text(Minecraft.getInstance().font, time, 235, 85, 0xFFFFFFFF, false);
	}
}