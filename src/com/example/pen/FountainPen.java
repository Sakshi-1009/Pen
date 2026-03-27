package com.example.pen;

/**
 * A fountain pen with a removable cap.
 * Uses 2 ink units per character and supports refilling from an ink reservoir.
 */
public class FountainPen implements Pen {

    private Refill reservoir;
    private boolean capRemoved;

    public FountainPen(Refill reservoir) {
        this.reservoir = reservoir;
        this.capRemoved = false;
    }

    @Override
    public void open() {
        if (capRemoved) {
            System.out.println("[Fountain] Cap is already removed.");
            return;
        }
        capRemoved = true;
        System.out.println("[Fountain] Cap taken off. Ink loaded: " + reservoir.getInkColor());
    }

    @Override
    public void shut() {
        if (!capRemoved) {
            System.out.println("[Fountain] Cap is already in place.");
            return;
        }
        capRemoved = false;
        System.out.println("[Fountain] Cap secured back on.");
    }

    @Override
    public void write(String content) {
        if (!capRemoved) {
            System.out.println("[Fountain] Remove the cap before writing.");
            return;
        }
        if (!reservoir.hasInk()) {
            System.out.println("[Fountain] Reservoir empty — needs refill.");
            return;
        }

        int inkNeeded = content.length() * 2;
        int inkConsumed = reservoir.useInk(inkNeeded);
        int charsWritten = inkConsumed / 2;

        String written = content.substring(0, Math.min(charsWritten, content.length()));
        System.out.println("[Fountain] Wrote: \"" + written + "\" | " + reservoir);

        if (charsWritten < content.length()) {
            System.out.println("[Fountain] Ran out of ink while writing!");
        }
    }

    @Override
    public void changeRefill(Refill r) {
        reservoir.replenish();
        System.out.println("[Fountain] Reservoir refilled to capacity. " + reservoir);
    }

    @Override
    public boolean isUncapped() {
        return capRemoved;
    }
}
