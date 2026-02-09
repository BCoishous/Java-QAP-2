/**
 * TestMyRectangle.java
 */
public class TestMyRectangle {
    public static void main(String[] args) {
        System.out.println("=== Testing MyRectangle Class ===\n");

        // Test constructor with MyPoint objects
        MyPoint topLeft1 = new MyPoint(1, 5);
        MyPoint bottomRight1 = new MyPoint(6, 1);
        MyRectangle rect1 = new MyRectangle(topLeft1, bottomRight1);
        
        System.out.println("Rectangle 1 created with MyPoint objects:");
        System.out.println(rect1);
        System.out.println("Width: " + rect1.getWidth());
        System.out.println("Height: " + rect1.getHeight());
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Perimeter: " + rect1.getPerimeter());
        System.out.println("Center: " + rect1.getCenter());
        System.out.println();

        // Test constructor with coordinates
        MyRectangle rect2 = new MyRectangle(0, 10, 5, 0);
        System.out.println("Rectangle 2 created with coordinates (0,10) to (5,0):");
        System.out.println(rect2);
        System.out.println("Width: " + rect2.getWidth());
        System.out.println("Height: " + rect2.getHeight());
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Perimeter: " + rect2.getPerimeter());
        System.out.println("Center: " + rect2.getCenter());
        System.out.println();

        // Test getters
        System.out.println("Testing getters for Rectangle 1:");
        System.out.println("Top-left: " + rect1.getTopLeft());
        System.out.println("Bottom-right: " + rect1.getBottomRight());
        System.out.println("Top-left X: " + rect1.getTopLeftX());
        System.out.println("Top-left Y: " + rect1.getTopLeftY());
        System.out.println("Bottom-right X: " + rect1.getBottomRightX());
        System.out.println("Bottom-right Y: " + rect1.getBottomRightY());
        System.out.println();

        // Test setters
        System.out.println("Testing setters - changing Rectangle 2's dimensions:");
        rect2.setTopLeftXY(2, 8);
        rect2.setBottomRightXY(8, 2);
        System.out.println(rect2);
        System.out.println("New area: " + rect2.getArea());
        System.out.println("New perimeter: " + rect2.getPerimeter());
        System.out.println();

        // Test contains method
        MyPoint testPoint1 = new MyPoint(3, 3);
        MyPoint testPoint2 = new MyPoint(10, 10);
        System.out.println("Testing contains method:");
        System.out.println("Does Rectangle 1 contain point " + testPoint1 + "? " + 
                           rect1.contains(testPoint1));
        System.out.println("Does Rectangle 1 contain point " + testPoint2 + "? " + 
                           rect1.contains(testPoint2));
        System.out.println();

        // Test overlaps method
        MyRectangle rect3 = new MyRectangle(4, 4, 8, 0);
        MyRectangle rect4 = new MyRectangle(10, 10, 15, 5);
        System.out.println("Testing overlaps method:");
        System.out.println("Rectangle 1: " + rect1);
        System.out.println("Rectangle 3: " + rect3);
        System.out.println("Do they overlap? " + rect1.overlaps(rect3));
        System.out.println();
        System.out.println("Rectangle 1: " + rect1);
        System.out.println("Rectangle 4: " + rect4);
        System.out.println("Do they overlap? " + rect1.overlaps(rect4));
        System.out.println();

        // Create a square
        MyRectangle square = new MyRectangle(0, 5, 5, 0);
        System.out.println("Square: " + square);
        System.out.println("Width: " + square.getWidth());
        System.out.println("Height: " + square.getHeight());
        System.out.println("Area: " + square.getArea());
        System.out.println("Is it a square? " + (square.getWidth() == square.getHeight()));
        System.out.println();

        System.out.println("=== All tests completed successfully! ===");
    }
}
