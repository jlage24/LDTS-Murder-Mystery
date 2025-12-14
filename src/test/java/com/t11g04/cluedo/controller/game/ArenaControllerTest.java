package com.t11g04.cluedo.controller.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Weapon;
import com.t11g04.cluedo.states.NotebookState;
import com.t11g04.cluedo.states.AccusationState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArenaControllerTest {
    private ArenaController controller;
    private Arena arena;
    private Game game;
    private GUI gui;
    private Player player;
    private Notebook notebook;

    @BeforeEach
    public void setUp() {
        arena = Mockito.mock(Arena.class);
        game = Mockito.mock(Game.class);
        gui = Mockito.mock(GUI.class);
        player = Mockito.mock(Player.class);
        notebook = Mockito.mock(Notebook.class);

        Mockito.when(arena.getPlayer()).thenReturn(player);
        Mockito.when(arena.getNotebook()).thenReturn(notebook);


        Mockito.when(arena.isEmpty(Mockito.any(Position.class))).thenReturn(true);

        controller = new ArenaController(arena);

    }

    @Test
    public void testPlayerMoveUp() throws IOException{
        Position startPos = Mockito.mock(Position.class);
        Position upPos = new Position(5, 4);

        Mockito.when(player.getPosition()).thenReturn(startPos);
        Mockito.when(startPos.getUp()).thenReturn(upPos);

        Mockito.when(gui.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowUp));

        controller.step(game, gui, 0);
        Mockito.verify(player, Mockito.times(1)).setPosition(upPos);
    }

}
