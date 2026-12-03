package game;

import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;

import java.awt.*;
import java.util.HashMap;
import java.util.List;

public class Elevator {
    public enum Option {
        NEXT_LEVEL("NÄSTA NIVÅ"),
        SHOP("SHOP"),
        STATS("STATS"),
        ELEVATOR("ELEVATOR");

        private final String label;

        Option(String label) {
            this.label = label;
        }
        public String getLabel() {
            return label;
        }
    }

    public record StatSummary(double time, int enemiesKilled) {}

    private int floor = 0;
    private Option currentOption = Option.ELEVATOR;
    private final Stats gameStats;
    private Texture text;

    public Elevator(Stats gameStats) {
        this.gameStats = gameStats;
    }

    public int getFloor() {
        return floor;
    }

    public Option getCurrentOption() {
        return currentOption;
    }

    public void selectOption(Option option) {
        if (option == null) return;
        this.currentOption = option;

        if (option == Option.NEXT_LEVEL) {
            floor++;
        }
    }

    public boolean goToShop(){
        return getCurrentOption() == Option.SHOP;
    }

    public StatSummary getFloorStats() {
        return new StatSummary(gameStats.getFloortimer(), gameStats.getFloorEnemiesKilled());
    }

    public StatSummary getTotalStats() {

        return new StatSummary(gameStats.getTotalTime(), gameStats.getTotalEnemiesKilled());
    }
    protected final void queueTextures(List<Texture> out) {
        out.add(this.text);
    }
}


