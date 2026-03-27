package com.example.pen;

public class App {

    public static void main(String[] args) {

        // Demonstrate BallPointPen usage
        System.out.println("=== BallPoint Pen Test ===");
        Refill blueRefill = new Refill(InkColor.BLUE, 20);
        Pen ballPen = new BallPointPen(blueRefill);

        ballPen.write("test");
        ballPen.open();
        ballPen.write("Hello World");
        ballPen.write("More text");
        ballPen.write("nothing");

        ballPen.changeRefill(new Refill(InkColor.BLACK, 20));
        ballPen.write("Back in action");
        ballPen.shut();

        // Demonstrate FountainPen usage
        System.out.println("\n=== Fountain Pen Test ===");
        Refill blackRefill = new Refill(InkColor.BLACK, 30);
        Pen fountainPen = new FountainPen(blackRefill);

        fountainPen.open();
        fountainPen.write("Elegant");
        fountainPen.write("Writing");
        fountainPen.write("More");

        fountainPen.changeRefill(null);
        fountainPen.write("Refilled");
        fountainPen.shut();

        // Demonstrate MarkerPen usage
        System.out.println("\n=== Marker Pen Test ===");
        Refill redRefill = new Refill(InkColor.RED, 30);
        Pen marker = new MarkerPen(redRefill);

        marker.open();
        marker.write("BOLD");
        marker.write("HEADING");

        try {
            marker.changeRefill(new Refill(InkColor.RED, 30));
        } catch (UnsupportedOperationException e) {
            System.out.println("[Marker] Refill failed: " + e.getMessage());
        }

        marker.shut();
    }
}
