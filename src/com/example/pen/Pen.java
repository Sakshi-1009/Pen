package com.example.pen;

/**
 * Common contract for all pen types.
 * Each implementation must define how the pen opens, writes, closes, and handles refills.
 */
public interface Pen {

    void open();

    void shut();

    void write(String content);

    void changeRefill(Refill r);

    boolean isUncapped();
}
