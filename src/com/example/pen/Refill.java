package com.example.pen;

/**
 * Encapsulates ink storage for a pen, tracking color, max capacity, and current ink level.
 */
public class Refill {

    private final InkColor color;
    private final int maxUnits;
    private int currentLevel;

    public Refill(InkColor color, int maxUnits) {
        this.color = color;
        this.maxUnits = maxUnits;
        this.currentLevel = maxUnits;
    }

    public InkColor getInkColor() {
        return color;
    }

    public int getRemaining() {
        return currentLevel;
    }

    public int getCapacity() {
        return maxUnits;
    }

    public boolean hasInk() {
        return currentLevel > 0;
    }

    public int useInk(int amount) {
        int consumed = Math.min(amount, currentLevel);
        currentLevel -= consumed;
        return consumed;
    }

    public void replenish() {
        this.currentLevel = maxUnits;
    }

    @Override
    public String toString() {
        return color + " (" + currentLevel + "/" + maxUnits + ")";
    }
}
