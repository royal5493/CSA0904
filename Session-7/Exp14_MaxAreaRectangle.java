/**
 * CSA0904 - Programming in Java | Session 7 - Lab Experiment 14
 * Rectangle Class: Find the rectangle with the maximum area among n Rectangle objects.
 */

class Rectangle {
    private String id;
    private double length;
    private double width;

    public Rectangle(String id, double length, double width) {
        this.id = id;
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    public String getId() {
        return id;
    }

    public String toString() {
        return String.format("%s (L=%.2f, W=%.2f, Area=%.2f, Perimeter=%.2f)",
                id, length, width, area(), perimeter());
    }
}

public class Exp14_MaxAreaRectangle {
    public static Rectangle findMaxArea(Rectangle[] rects) {
        if (rects == null || rects.length == 0) {
            return null;
        }
        Rectangle maxRect = rects[0];
        for (int i = 1; i < rects.length; i++) {
            if (rects[i].area() > maxRect.area()) {
                maxRect = rects[i];
            }
        }
        return maxRect;
    }

    public static void main(String[] args) {
        System.out.println("=== Exp 14: Maximum Area Rectangle among N Objects ===");
        Rectangle[] rects = {
            new Rectangle("R1", 5.0, 4.0),
            new Rectangle("R2", 8.5, 6.0),
            new Rectangle("R3", 12.0, 3.5),
            new Rectangle("R4", 9.0, 7.5),
            new Rectangle("R5", 10.0, 5.2)
        };

        System.out.println("List of Rectangles:");
        for (Rectangle r : rects) {
            System.out.println("  " + r);
        }

        Rectangle maxRect = findMaxArea(rects);
        System.out.println("\nRectangle with Maximum Area:");
        System.out.println("  -> " + maxRect);
    }
}
