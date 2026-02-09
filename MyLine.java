/**
 * MyLine.java
 */
public class MyLine {
    private MyPoint begin;
    private MyPoint end;

    /**
     * @param begin
     * @param end 
     */
    public MyLine(MyPoint begin, MyPoint end) {
        this.begin = begin;
        this.end = end;
    }

    /**
     * @param x1 
     * @param y1 
     * @param x2 
     * @param y2 
     */
    public MyLine(int x1, int y1, int x2, int y2) {
        this.begin = new MyPoint(x1, y1);
        this.end = new MyPoint(x2, y2);
    }

    /**
     * Gets the begin point
     * @return 
     */
    public MyPoint getBegin() {
        return begin;
    }

    /**
     * Gets the end point
     * @return 
     */
    public MyPoint getEnd() {
        return end;
    }

    /**
     * Sets the begin point
     * @param begin 
     */
    public void setBegin(MyPoint begin) {
        this.begin = begin;
    }

    /**
     * Sets the end point
     * @param end 
     */
    public void setEnd(MyPoint end) {
        this.end = end;
    }

    /**
     * @return 
     */
    public int getBeginX() {
        return begin.getX();
    }

    /**
     * @return 
     */
    public int getBeginY() {
        return begin.getY();
    }

    /**
     * @return 
     */
    public int getEndX() {
        return end.getX();
    }

    /**
     * @return 
     */
    public int getEndY() {
        return end.getY();
    }

    /**
     * @param x 
     */
    public void setBeginX(int x) {
        begin.setX(x);
    }

    /**
     * @param y 
     */
    public void setBeginY(int y) {
        begin.setY(y);
    }

    /**
     * @param x 
     */
    public void setEndX(int x) {
        end.setX(x);
    }

    /**
     * @param y 
     */
    public void setEndY(int y) {
        end.setY(y);
    }

    /**
     * Sets both coordinates of begin point
     * @param x 
     * @param y 
     */
    public void setBeginXY(int x, int y) {
        begin.setXY(x, y);
    }

    /**
     * Sets both coordinates of end point
     * @param x 
     * @param y 
     */
    public void setEndXY(int x, int y) {
        end.setXY(x, y);
    }

    /**
     * Gets begin point coordinates as array
     * @return
     */
    public int[] getBeginXY() {
        return begin.getXY();
    }

    /**
     * Gets end point coordinates as array
     * @return 
     */
    public int[] getEndXY() {
        return end.getXY();
    }

    /**
     * Calculates the length of the line
     * @return 
     */
    public double getLength() {
        return begin.distance(end);
    }

    /**
     * Calculates the gradient (slope) of the line
     * @return
     */
    public double getGradient() {
        int xDiff = end.getX() - begin.getX();
        int yDiff = end.getY() - begin.getY();
        return Math.atan2(yDiff, xDiff);
    }

    /**
     * Returns string representation of the line
     * @return 
     */
    @Override
    public String toString() {
        return "MyLine[begin=" + begin + ", end=" + end + "]";
    }
}
