/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {

    private double width;
    private double height;

    /**
     * Creates a rectangle.
     *
     * @param width  the rectangle's width
     * @param height the rectangle's height
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the rectangle's area
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales this rectangle by the given factor.
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Reports whether this rectangle is larger than another rectangle.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a larger area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}