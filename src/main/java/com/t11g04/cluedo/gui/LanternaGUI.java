package com.t11g04.cluedo.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private final TextGraphics graphics;

    public LanternaGUI(int width, int height) throws IOException {
        // Create a terminal window
        Terminal terminal = new DefaultTerminalFactory().setInitialTerminalSize(new TerminalSize(width, height)).createTerminal();

        // Wrap the terminal in a screen
        this.screen = new TerminalScreen(terminal);
        this.graphics = screen.newTextGraphics();

        this.screen.setCursorPosition(null); // no cursor needed
        this.screen.startScreen(); // the screen must be started
        this.screen.doResizeIfNecessary(); // resize screen if necessary
    }

    @Override
    public void drawText(int x, int y, String text, String color) {
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(x, y, text);
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public KeyStroke getNextAction() throws IOException {
        return screen.pollInput();
    }
}
