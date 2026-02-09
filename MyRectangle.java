/**
 * MyRectangle.java
 */
public class MyRectangle {
    private MyPoint topLeft;
    private MyPoint bottomRight;

    /**
     * @param topLeft 
     * @param bottomRight 
     */
    public MyRectangle(MyPoint topLeft, MyPoint bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

    /**
     * Constructor with coordinates for corners
     * @param x1 
     * @param y1 
     * @param x2 
     * @param y2 
     */
    public MyRectangle(int x1, int y1, int x2, int y2) {
        this.topLeft = new MyPoint(x1, y1);
        this.bottomRight = new MyPoint(x2, y2);
    }

    /**
     * Gets the top-left corner point
     * @return 
     */
    public MyPoint getTopLeft() {
        return topLeft;
    }

    /**
     * Gets the bottom-right corner point
     * @return 
     */
    public MyPoint getBottomRight() {
        return bottomRight;
    }

    /**
     * Sets the top-left corner point
     * @param topLeft 
     */
    public void setTopLeft(MyPoint topLeft) {
        this.topLeft = topLeft;
    }

    /**
     * Sets the bottom-right corner point
     * @param bottomRight
     */
    public void setBottomRight(MyPoint bottomRight) {
        this.bottomRight = bottomRight;
    }

    /**
     * Gets the x-coordinate of top-left corner
     * @return 
     */
    public int getTopLeftX() {
        return topLeft.getX();
    }

    /**
     * Gets the y-coordinate of top-left corner
     * @return
     */
    public int getTopLeftY() {
        return topLeft.getY();
    }

    /**
     * Gets the x-coordinate of bottom-right corner
     * @return 
     */
    public int getBottomRightX() {
        return bottomRight.getX();
    }

    /**
     * Gets the y-coordinate of bottom-right corner
     * @return 
     */
    public int getBottomRightY() {
        return bottomRight.getY();
    }

    /**
     * Sets the x-coordinate of top-left corner
     * @param x 
     */
    public void setTopLeftX(int x) {
        topLeft.setX(x);
    }

    /**
     * Sets the y-coordinate of top-left corner
     * @param y
     */
    public void setTopLeftY(int y) {
        topLeft.setY(y);
    }

    /**
     * Sets both coordinates of top-left corner
     * @param x 
     * @param y 
     */
    public void setTopLeftXY(int x, int y) {
        topLeft.setXY(x, y);
    }

    /**
     * Sets the x-coordinate of bottom-right corner
     * @param x 
     */
    public void setBottomRightX(int x) {
        bottomRight.setX(x);
    }

    /**
     * Sets the y-coordinate of bottom-right corner
     * @param y 
     */
    public void setBottomRightY(int y) {
        bottomRight.setY(y);
    }

    /**
     * Sets both coordinates of bottom-right corner
     * @param x 
     * @param y 
     */
    public void setBottomRightXY(int x, int y) {
        bottomRight.setXY(x, y);
    }

    /**
     * Calculates the width of the rectangle
     * @return 
     */
    public int getWidth() {
        return Math.abs(bottomRight.getX() - topLeft.getX());
    }

    /**
     * Calculates the height of the rectangle
     * @return 
     */
    public int getHeight() {
        return Math.abs(bottomRight.getY() - topLeft.getY());
    }

    /**
     * Calculates the area of the rectangle
     * @return 
     */
    public double getArea() {
        return getWidth() * getHeight();
    }

    /**
     * Calculates the perimeter of the rectangle
     * @return 
     */
    public double getPerimeter() {
        return 2 * (getWidth() + getHeight());
    }

    /**
     * Gets the center point of the rectangle
     * @return 
     */
    public MyPoint getCenter() {
        int centerX = (topLeft.getX() + bottomRight.getX()) / 2;
        int centerY = (topLeft.getY() + bottomRight.getY()) / 2;
        return new MyPoint(centerX, centerY);
    }

    /**
     * Checks if a point is inside the rectangle
     * @param point 
     * @return 
     */
    public boolean contains(MyPoint point) {
        int x = point.getX();
        int y = point.getY();
        return x >= topLeft.getX() && x <= bottomRight.getX() &&
               y >= topLeft.getY() && y <= bottomRight.getY();
    }

    /**
     * Checks if another rectangle overlaps with this one
     * @param another 
     * @return 
     */
    public boolean overlaps(MyRectangle another) {
        return !(this.bottomRight.getX() < another.topLeft.getX() ||
                 this.topLeft.getX() > another.bottomRight.getX() ||
                 this.bottomRight.getY() < another.topLeft.getY() ||
                 this.topLeft.getY() > another.bottomRight.getY());
    }

    /**
     * @return 
     */
    @Override
    public String toString() {
        return "MyRectangle[topLeft=" + topLeft + ", bottomRight=" + bottomRight + "]";
    }
}
