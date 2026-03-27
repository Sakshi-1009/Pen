package com.example.pen;

/**
 * A marker pen with a removable lid.
 * Consumes 3 ink units per character and does not support refilling.
 */
public class MarkerPen implements Pen {

    private final Refill inkSupply;
    private boolean lidRemoved;

    public MarkerPen(Refill inkSupply) {
        this.inkSupply = inkSupply;
        this.lidRemoved = false;
    }

    @Override
    public void open() {
        if (lidRemoved) {
            System.out.println("[Marker] Lid is already off.");
            return;
        }
        lidRemoved = true;
        System.out.println("[Marker] Lid popped off. Ink color: " + inkSupply.getInkColor());
    }

    @Override
    public void shut() {
        if (!lidRemoved) {
            System.out.println("[Marker] Lid is already placed.");
            return;
        }
        lidRemoved = false;
        System.out.println("[Marker] Lid snapped back on.");
    }

    @Override
    public void write(String content) {
        if (!lidRemoved) {
            System.out.println("[Marker] Pop the lid off first.");
            return;
        }
        if (!inkSupply.hasInk()) {
            System.out.println("[Marker] Ink has completely dried up.");
            return;
        }

        int inkNeeded = content.length() * 3;
        int inkConsumed = inkSupply.useInk(inkNeeded);
        int charsDrawn = inkConsumed / 3;

        String written = content.substring(0, Math.min(charsDrawn, content.length()));
        System.out.println("[Marker] Wrote: \"" + written + "\" | " + inkSupply);

        if (charsDrawn < content.length()) {
            System.out.println("[Marker] Ink depleted while writing!");
        }
    }

    @Override
    public void changeRefill(Refill r) {
        throw new UnsupportedOperationException("Markers are disposable — refilling is not supported.");
    }

    @Override
    public boolean isUncapped() {
        return lidRemoved;
    }
}
