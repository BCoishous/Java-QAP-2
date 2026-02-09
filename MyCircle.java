/**
 * MyCircle.java
 */
public class MyCircle {
    private MyPoint center;
    private int radius;

    /**
     * Constructor with center point and radius
     * @param center 
     * @param radius 
     */
    public MyCircle(MyPoint center, int radius) {
        this.center = center;
        this.radius = radius;
    }

    /**
     * Constructor with center coordinates and radius
     * @param x 
     * @param y
     * @param radius
     */
    public MyCircle(int x, int y, int radius) {
        this.center = new MyPoint(x, y);
        this.radius = radius;
    }

    /**
     * Gets the center point
     * @return 
     */
    public MyPoint getCenter() {
        return center;
    }

    /**
     * Sets the center point
     * @param center 
     */
    public void setCenter(MyPoint center) {
        this.center = center;
    }

    /**
     * Gets the radius
     * @return 
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Sets the radius
     * @param radius 
     */
    public void setRadius(int radius) {
        this.radius = radius;
    }

    /**
     * Gets the x-coordinate of center
     * @return 
     */
    public int getCenterX() {
        return center.getX();
    }

    /**
     * Gets the y-coordinate of center
     * @return 
     */
    public int getCenterY() {
        return center.getY();
    }

    /**
     * Sets the x-coordinate of center
     * @param x 
     */
    public void setCenterX(int x) {
        center.setX(x);
    }

    /**
     * Sets the y-coordinate of center
     * @param y 
     */
    public void setCenterY(int y) {
        center.setY(y);
    }

    /**
     * Sets both coordinates of center
     * @param x 
     * @param y 
     */
    public void setCenterXY(int x, int y) {
        center.setXY(x, y);
    }

    /**
     * Calculates the area of the circle
     * @return
     */
    public double getArea() {
        return Math.PI * radius * radius;
    }

    /**
     * Calculates the circumference of the circle
     * @return 
     */
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    /**
     * Calculates the diameter of the circle
     * @return 
     */
    public int getDiameter() {
        return 2 * radius;
    }

    /**
     * @param point 
     * @return
     */
    public boolean contains(MyPoint point) {
        return center.distance(point) <= radius;
    }

    /**
     * Checks if another circle overlaps with this one
     * @param another 
     * @return 
     */
    public boolean overlaps(MyCircle another) {
        double distance = this.center.distance(another.center);
        return distance < (this.radius + another.radius);
    }

    /**
     * @return 
     */
    @Override
    public String toString() {
        return "MyCircle[center=" + center + ", radius=" + radius + "]";
    }
}
