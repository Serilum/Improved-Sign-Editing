package com.serilum.improvedsignediting.events;

import com.natamus.collective.functions.ScreenFunctions;
import com.serilum.improvedsignediting.util.Util;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;

public class SignEditEvent {
	public static boolean onCharTyped(AbstractSignEditScreen signEditScreen, String typedText) {
		if (!Util.isImprovedEditingActive()) {
			return false;
		}

		int signLine = ScreenFunctions.getSignLineFromScreen(signEditScreen);
		if (signLine == 3) {
			return false;
		}

		String[] messages = ScreenFunctions.getSignMessagesFromScreen(signEditScreen);
		String lineText = messages[signLine];
		String typedLine = lineText + typedText;
		if (Util.fitsOnSign(signEditScreen, typedLine)) {
			return false;
		}

		if (!messages[signLine + 1].isEmpty() || !Util.isCursorAt(signEditScreen, lineText.length())) {
			return false;
		}

		String keptText = Util.getTextBeforeLastWord(typedLine);
		String movedText = Util.getLastWord(typedLine);
		if (keptText.isEmpty() || !Util.fitsOnSign(signEditScreen, movedText)) {
			keptText = lineText;
			movedText = typedText;
		}

		ScreenFunctions.signSetMessage(signEditScreen, keptText, signLine, false);
		ScreenFunctions.signSetMessage(signEditScreen, movedText, signLine + 1, true);
		Util.moveCursorTo(signEditScreen, movedText.length());
		return true;
	}

	public static boolean onBackspacePressed(AbstractSignEditScreen signEditScreen) {
		if (!Util.isImprovedEditingActive()) {
			return false;
		}

		int signLine = ScreenFunctions.getSignLineFromScreen(signEditScreen);
		if (signLine == 0 || !Util.isCursorAt(signEditScreen, 0)) {
			return false;
		}

		String[] messages = ScreenFunctions.getSignMessagesFromScreen(signEditScreen);
		String lineText = messages[signLine];
		String joinedText = Util.joinLines(messages[signLine - 1], lineText);
		if (!Util.fitsOnSign(signEditScreen, joinedText)) {
			return false;
		}

		ScreenFunctions.signSetMessage(signEditScreen, "", signLine, false);
		ScreenFunctions.signSetMessage(signEditScreen, joinedText, signLine - 1, true);
		Util.moveCursorTo(signEditScreen, joinedText.length() - lineText.length());
		return true;
	}
}
