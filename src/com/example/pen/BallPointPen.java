package com.example.pen;

/**
 * A ball-point pen that uses a click mechanism to extend/retract.
 * Consumes 1 ink unit per character and supports cartridge replacement.
 */
public class BallPointPen implements Pen {

    private Refill cartridge;
    private boolean extended;

    public BallPointPen(Refill cartridge) {
        this.cartridge = cartridge;
        this.extended = false;
    }

    @Override
    public void open() {
        if (extended) {
            System.out.println("[BallPoint] Already extended, ignoring.");
            return;
        }
        extended = true;
        System.out.println("[BallPoint] Clicked open. Loaded ink: " + cartridge.getInkColor());
    }

    @Override
    public void shut() {
        if (!extended) {
            System.out.println("[BallPoint] Already retracted.");
            return;
        }
        extended = false;
        System.out.println("[BallPoint] Clicked shut.");
    }

    @Override
    public void write(String content) {
        if (!extended) {
            System.out.println("[BallPoint] Pen is retracted — click open first.");
            return;
        }
        if (!cartridge.hasInk()) {
            System.out.println("[BallPoint] Out of ink. Swap the cartridge.");
            return;
        }

        int needed = content.length();
        int consumed = cartridge.useInk(needed);

        String written = content.substring(0, consumed);
        System.out.println("[BallPoint] Wrote: \"" + written + "\" | " + cartridge);

        if (consumed < needed) {
            System.out.println("[BallPoint] Ink ran out mid-write!");
        }
    }

    @Override
    public void changeRefill(Refill r) {
        this.cartridge = r;
        System.out.println("[BallPoint] Cartridge replaced. Now loaded: " + r);
    }

    @Override
    public boolean isUncapped() {
        return extended;
    }
}
