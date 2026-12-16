package com.serilum.improvedsignediting.mixin;

import com.serilum.improvedsignediting.events.SignEditEvent;
import com.serilum.improvedsignediting.util.Util;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.input.CharacterEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EditBox.class, priority = 1001)
public class EditBoxMixin {
	@Inject(method = "charTyped(Lnet/minecraft/client/input/CharacterEvent;)Z", at = @At(value = "HEAD"), cancellable = true)
	public void charTyped(CharacterEvent event, CallbackInfoReturnable<Boolean> cir) {
		if (!event.isAllowedChatCharacter()) {
			return;
		}

		AbstractSignEditScreen signEditScreen = Util.getSignEditScreenOfField((EditBox)(Object)this);
		if (signEditScreen == null) {
			return;
		}

		if (SignEditEvent.onCharTyped(signEditScreen, event.codepointAsString())) {
			cir.setReturnValue(true);
		}
	}
}
