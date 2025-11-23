package com.t11g04.cluedo.gui;

import com.googlecode.lanterna.graphics.TextGraphics;
import java.io.IOException;

public interface GUI {
    void drawText(int x, int y, String text, String color);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;
}