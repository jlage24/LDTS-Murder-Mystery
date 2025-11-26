package com.t11g04.cluedo.model.game.arena;

import com.t11g04.cluedo.model.game.Arena;
import org.junit.jupiter.api.Test;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class LoaderArenaBuilderTest {
    @Test
    void createArena() throws IOException {
        LoaderArenaBuilder builder = new LoaderArenaBuilder("test_map");
        Arena arena = builder.createArena();

        assertNotNull(arena);
        assertFalse(arena.getWalls().isEmpty());
    }
}
