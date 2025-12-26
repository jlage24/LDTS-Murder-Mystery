package com.t11g04.cluedo.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.Font;
import java.awt.Window;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private final TextGraphics graphics;

    private static final int GAME_WIDTH = 100;
    private static final int GAME_HEIGHT = 50;

    private int offsetX = 0;
    private int offsetY = 0;

    public LanternaGUI(int width, int height) throws IOException {
        // Create a terminal window
        try {
            // Load font
            URL resource = getClass().getClassLoader().getResource("fonts/JetBrainsMono-Regular.ttf");
            if (resource == null) {
                throw new IOException("Font file not found!");
            }

            File fontFile = new File(resource.toURI());
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);

            // Adjust font size
            Font loadedFont = font.deriveFont(Font.PLAIN, 12f);

            // Create Font Configuration
            AWTTerminalFontConfiguration fontConfig =
                    AWTTerminalFontConfiguration.newInstance(loadedFont);

            // Create Terminal
            Terminal terminal = new DefaultTerminalFactory()
                    .setInitialTerminalSize(new TerminalSize(width, height))
                    .setTerminalEmulatorFontConfiguration(fontConfig)
                    .setForceAWTOverSwing(true)
                    .createTerminal();

            if (terminal instanceof Window) {
                ((Window) terminal).addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        try {
                            screen.close();
                            ((Window) terminal).dispose();
                            System.exit(0);
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }
                    }
                });
            }

            // Wrap the terminal in a screen
            this.screen = new TerminalScreen(terminal);
            this.graphics = screen.newTextGraphics();

            this.screen.setCursorPosition(null); // no cursor needed
            this.screen.startScreen(); // the screen must be started
            this.screen.doResizeIfNecessary(); // resize screen if necessary

            updateOffsets();
        } catch (Exception e) {
            throw new IOException("Failed to load custom font: " + e.getMessage(), e);
        }
    }

    @Override
    public void drawText(int x, int y, String text, String color) {
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(x + offsetX, y + offsetY, text);
    }

    @Override
    public void clear() {
        screen.doResizeIfNecessary();
        updateOffsets();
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

    private void updateOffsets() {
        TerminalSize termSize = screen.getTerminalSize();

        int termWidth = termSize.getColumns();
        int termHeight = termSize.getRows();

        offsetX = Math.max(0, (termWidth - GAME_WIDTH) / 2);
        offsetY = Math.max(0, (termHeight - GAME_HEIGHT) / 2);
    }
}
