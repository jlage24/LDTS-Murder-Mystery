package com.t11g04.cluedo.viewer.game;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t11g04.cluedo.model.Position;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class SpriteRenderer {
    private static final Map<String, BufferedImage> spriteCache = new HashMap<>();

    public static void drawSprite(TextGraphics graphics, Position position, String spritePath) throws IOException {
        BufferedImage sprite = loadSprite(spritePath);

        for (int x = 0; x < sprite.getWidth(); x++) {
            for (int y = 0; y < sprite.getHeight(); y++) {
                int argb = sprite.getRGB(x, y);
                int alpha = (argb >> 24) & 0xff;
                if (alpha != 0) {
                    int red = (argb >> 16) & 0xff;
                    int green = (argb >> 8) & 0xff;
                    int blue = argb & 0xff;

                    TextColor color = new TextColor.RGB(red, green, blue);
                    TextCharacter c = new TextCharacter(' ', color, color);

                    graphics.setCharacter(
                            position.getX() + x,
                            position.getY() + y,
                            c
                    );
                }
            }
        }
    }

    private static BufferedImage loadSprite(String spritePath) throws IOException {
        if (spriteCache.containsKey(spritePath)) {
            return spriteCache.get(spritePath);
        }

        InputStream resourceStream = SpriteRenderer.class.getClassLoader().getResourceAsStream(spritePath);
        if (resourceStream == null) {
            throw new IOException("Sprite not found: " + spritePath);
        }

        BufferedImage sprite = ImageIO.read(resourceStream);
        spriteCache.put(spritePath, sprite);

        return sprite;
    }

    public static void clearCache() {
        spriteCache.clear();
    }
}
