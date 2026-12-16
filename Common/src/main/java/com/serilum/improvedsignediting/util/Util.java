package com.serilum.improvedsignediting.util;

import com.serilum.collective.functions.ScreenFunctions;
import com.serilum.improvedsignediting.config.ConfigHandler;
import com.serilum.improvedsignediting.data.Constants;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;

public class Util {
	public static boolean improvedEditingEnabled = true;
	public static boolean shouldResetButton = false;

	public static boolean isImprovedEditingActive() {
		return ConfigHandler.enableImprovedEditing && improvedEditingEnabled;
	}

	public static AbstractSignEditScreen getSignEditScreenOfField(EditBox editBox) {
		if (!(Constants.mc.gui.screen() instanceof AbstractSignEditScreen signEditScreen)) {
			return null;
		}

		if (ScreenFunctions.getSignFieldFromScreen(signEditScreen) != editBox) {
			return null;
		}

		return signEditScreen;
	}

	public static boolean fitsOnSign(AbstractSignEditScreen signEditScreen, String lineText) {
		int maxLineWidth = ScreenFunctions.getSignBlockEntityFromScreen(signEditScreen).getMaxTextLineWidth();
		return Constants.font.width(lineText) <= maxLineWidth;
	}

	public static boolean isCursorAt(AbstractSignEditScreen signEditScreen, int position) {
		EditBox signField = ScreenFunctions.getSignFieldFromScreen(signEditScreen);
		return signField.getCursorPosition() == position && signField.getHighlighted().isEmpty();
	}

	public static void moveCursorTo(AbstractSignEditScreen signEditScreen, int position) {
		ScreenFunctions.getSignFieldFromScreen(signEditScreen).moveCursorTo(position, false);
	}

	public static String getLastWord(String text) {
		return text.substring(text.lastIndexOf(" ") + 1);
	}

	public static String getTextBeforeLastWord(String text) {
		int lastSpaceIndex = text.lastIndexOf(" ");
		if (lastSpaceIndex < 0) {
			return "";
		}

		return text.substring(0, lastSpaceIndex).stripTrailing();
	}

	public static String joinLines(String previousLineText, String lineText) {
		if (previousLineText.isEmpty() || lineText.isEmpty() || previousLineText.endsWith(" ")) {
			return previousLineText + lineText;
		}

		return previousLineText + " " + lineText;
	}
}
