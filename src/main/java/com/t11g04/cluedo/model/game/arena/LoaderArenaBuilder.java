package com.t11g04.cluedo.model.game.arena;

import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.game.elements.Wall;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class LoaderArenaBuilder extends ArenaBuilder {
    private List<String> lines = new ArrayList<>();

    public LoaderArenaBuilder(String level, Difficulty difficulty) throws IOException {
        super(difficulty);
        URL resource = getClass().getClassLoader().getResource("maps/" + level + ".txt");
        if (resource == null) throw new IOException("File not found");

        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; ) {
            lines.add(line);
        }
    }

    @Override
    protected int getWidth() {
        int width = 0;
        for (String line : lines) width = Math.max(width, line.length());
        return width;
    }

    @Override
    protected int getHeight() {
        return lines.size();
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();
        for (int y = 0; y< lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '█') {
                    walls.add(new Wall(x, y));
                }
            }
        }
        return walls;
    }

    @Override
    public Arena createArena() {
        Arena arena = super.createArena();
        arena.setMapLines(lines);
        return arena;
    }
}
