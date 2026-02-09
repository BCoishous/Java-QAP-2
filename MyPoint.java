/**
 * MyPoint.java
 */
public class MyPoint {
    private int x;
    private int y;

    /**
     * Default constructor 
     */
    public MyPoint() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Constructor with x and y coordinates
     * @param x 
     * @param y 
     */
    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @return 
     */
    public int getX() {
        return x;
    }

    /**
     * @return 
     */
    public int getY() {
        return y;
    }

    /**
     * @param x 
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * @param y 
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Sets both x and y coordinates
     * @param x 
     * @param y 
     */
    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets both coordinates as an array
     * @return 
     */
    public int[] getXY() {
        return new int[]{x, y};
    }

    /**
     * Calculates distance from this point to another point
     * @param another 
     * @return 
     */
    public double distance(MyPoint another) {
        int xDiff = this.x - another.x;
        int yDiff = this.y - another.y;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }

    /**
     * Calculates distance from this point to coordinates (x, y)
     * @param x 
     * @param y 
     * @return 
     */
    public double distance(int x, int y) {
        int xDiff = this.x - x;
        int yDiff = this.y - y;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }

    /**
     * Calculates distance from this point to origin (0, 0)
     * @return 
     */
    public double distance() {
        return Math.sqrt(x * x + y * y);
    }

    /**
     * Returns string representation of the point
     * @return 
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
