/**
 * TestMyLine.java
 */
public class TestMyLine {
    public static void main(String[] args) {
        System.out.println("=== Testing MyLine Class ===\n");

        // Test constructor with MyPoint objects
        MyPoint p1 = new MyPoint(1, 2);
        MyPoint p2 = new MyPoint(4, 6);
        MyLine line1 = new MyLine(p1, p2);
        
        System.out.println("Line 1 created with MyPoint objects:");
        System.out.println(line1);
        System.out.println("Length: " + line1.getLength());
        System.out.println("Gradient: " + line1.getGradient() + " radians");
        System.out.println();

        // Test constructor with coordinates
        MyLine line2 = new MyLine(0, 0, 3, 4);
        System.out.println("Line 2 created with coordinates (0,0) to (3,4):");
        System.out.println(line2);
        System.out.println("Length: " + line2.getLength());
        System.out.println("Gradient: " + line2.getGradient() + " radians");
        System.out.println();

        // Test getters
        System.out.println("Testing getters for Line 1:");
        System.out.println("Begin point: " + line1.getBegin());
        System.out.println("End point: " + line1.getEnd());
        System.out.println("Begin X: " + line1.getBeginX());
        System.out.println("Begin Y: " + line1.getBeginY());
        System.out.println("End X: " + line1.getEndX());
        System.out.println("End Y: " + line1.getEndY());
        System.out.println();

        // Test setters
        System.out.println("Testing setters - changing Line 2's end point to (10, 10):");
        line2.setEndXY(10, 10);
        System.out.println(line2);
        System.out.println("New length: " + line2.getLength());
        System.out.println();

        // Test setting individual coordinates
        System.out.println("Setting Line 1's begin point to (5, 5):");
        line1.setBeginX(5);
        line1.setBeginY(5);
        System.out.println(line1);
        System.out.println("New length: " + line1.getLength());
        System.out.println();

        // Create a horizontal line
        MyLine horizontalLine = new MyLine(0, 5, 10, 5);
        System.out.println("Horizontal line: " + horizontalLine);
        System.out.println("Length: " + horizontalLine.getLength());
        System.out.println("Gradient: " + horizontalLine.getGradient() + " radians (should be 0)");
        System.out.println();

        // Create a vertical line
        MyLine verticalLine = new MyLine(5, 0, 5, 10);
        System.out.println("Vertical line: " + verticalLine);
        System.out.println("Length: " + verticalLine.getLength());
        System.out.println("Gradient: " + verticalLine.getGradient() + " radians (should be π/2)");
        System.out.println();

        System.out.println("=== All tests completed successfully! ===");
    }
}
