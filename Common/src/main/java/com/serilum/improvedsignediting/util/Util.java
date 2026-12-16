package com.serilum.improvedsignediting.util;

import com.natamus.collective.functions.ScreenFunctions;
import com.serilum.improvedsignediting.config.ConfigHandler;
import com.serilum.improvedsignediting.data.Constants;
import net.minecraft.client.gui.font.TextFieldHelper;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;

public class Util {
	public static boolean improvedEditingEnabled = true;
	public static boolean shouldResetButton = false;

	public static boolean isImprovedEditingActive() {
		return ConfigHandler.enableImprovedEditing && improvedEditingEnabled;
	}

	public static boolean fitsOnSign(AbstractSignEditScreen signEditScreen, String lineText) {
		int maxLineWidth = ScreenFunctions.getSignBlockEntityFromScreen(signEditScreen).getMaxTextLineWidth();
		return Constants.font.width(lineText) <= maxLineWidth;
	}

	public static boolean isCursorAt(AbstractSignEditScreen signEditScreen, int position) {
		TextFieldHelper signField = ScreenFunctions.getSignFieldFromScreen(signEditScreen);
		return signField.getCursorPos() == position && signField.getSelectionPos() == position;
	}

	public static void moveCursorTo(AbstractSignEditScreen signEditScreen, int position) {
		ScreenFunctions.getSignFieldFromScreen(signEditScreen).setCursorPos(position, false);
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
