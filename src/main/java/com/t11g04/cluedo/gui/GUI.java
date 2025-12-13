package com.t11g04.cluedo.gui;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;

public interface GUI {
    KeyStroke getNextAction() throws IOException;

    TextGraphics getTextGraphics();

    void drawText(int x, int y, String text, String color);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;
}