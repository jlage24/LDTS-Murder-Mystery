package com.t11g04.cluedo.model.game;

import java.util.Random;
import com.t11g04.cluedo.model.game.elements.Potion;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.elements.Culprit;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.Difficulty;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private List<Wall> walls;
    private Player player;
    private Notebook notebook;
    private Solution solution;
    private List<Card> scatteredClues;
    private List<ClueItem> clues;
    private List<String> mapLines;
    private Culprit culprit;
    private Potion potion;
    private boolean potionOnMap;
    private int playerStepCount;
    private int stepsSinceLastPotion;
    private int potionEffectRemaining;
    private final Random random = new Random();
    private final Difficulty difficulty;

    public Arena(int width, int height, Difficulty difficulty) {
        this.width = width;
        this.height = height;
        this.difficulty = difficulty;
        this.clues = new ArrayList<>();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Player getPlayer(){
        return player;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public Notebook getNotebook(){
        return notebook;
    }

    public Solution getSolution() {
        return solution;
    }

    public List<Card> getScatteredClues(){
        return scatteredClues;
    }

    public List<ClueItem> getClues() {
        return clues;
    }

    public List<String> getMapLines() {
        return mapLines;
    }

    public Culprit getCulprit() {return culprit; }

    public Difficulty getDifficulty() {return difficulty; }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setPlayer(Player player){
        this.player = player;
    }

    public void setNotebook(Notebook notebook) {
        this.notebook = notebook;
    }

    public void setSolution(Solution solution) {
        this.solution = solution;
    }

    public void setScatteredClues(List<Card> clues) {
        this.scatteredClues = clues;
    }

    public void setClues(List<ClueItem> clues) {
        this.clues = clues;
    }

    public void setMapLines(List<String> mapLines) {
        this.mapLines = mapLines;
    }

    public void setCulprit(Culprit culprit) {this.culprit = culprit; }

    public boolean isEmpty(Position position){
        // Check bounds
        if (position.getX() < 0 || position.getX() >= width ||
            position.getY() < 0 || position.getY() >= height) {
            return false;
        }
        // Check Walls
        for (Wall wall : walls){
            if (wall.getPosition().equals(position)) {
                return false;
            }
        }
        return true;
    }

    public boolean hasPotionOnMap() {
        return potionOnMap && potion != null;
    }

    public Potion getPotion() {
        return potion;
    }

    public boolean isPotionEffectActive() {
        return potionEffectRemaining > 0;
    }

    public void onPlayerMoved() {
        if (difficulty != Difficulty.HARD) return;

        playerStepCount++;
        stepsSinceLastPotion++;

        if (potionEffectRemaining > 0) {
            potionEffectRemaining--;
        }

        if (hasPotionOnMap() && potion.isAt(getPlayer().getPosition())) {
            potionOnMap = false;
            potion = null;
            potionEffectRemaining = 30;
            stepsSinceLastPotion = 0;
            return;
        }

        if (!hasPotionOnMap() && potionEffectRemaining == 0 && stepsSinceLastPotion >= 30) {
            spawnPotion();
            stepsSinceLastPotion = 0;
        }
    }

    public boolean culpritShouldMoveNow() {
        if (potionEffectRemaining <= 0) return true;
        int stepsWithEffect = 30 - potionEffectRemaining;
        return stepsWithEffect % 2 == 0;
    }

    private void spawnPotion() {
        Position pos;

        for (int i = 0; i < 1000; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            pos = new Position(x, y);

            if (isFreeCell(pos)) {
                this.potion = new Potion(pos);
                this.potionOnMap = true;
                return;
            }
        }
    }

    private boolean isFreeCell(Position pos) {
        if (pos.getX() < 0 || pos.getX() >= width || pos.getY() < 0 || pos.getY() >= height)
            return false;

        for (Wall wall : walls) {
            if (wall.getPosition().equals(pos)) return false;
        }

        if (player != null && player.getPosition().equals(pos)) return false;

        if (clues != null) {
            for (ClueItem clue : clues) {
                if (clue.getPosition().equals(pos)) return false;
            }
        }

        if (culprit != null && culprit.getPosition().equals(pos)) return false;

        return true;
    }




}
