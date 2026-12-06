public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width,double height){
        this.width = width;
        this.height = height;
    }

    public double area(){
        return width * height;
    }

    /**
     * scales this rectangle by the given factor.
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
     * @return true if this rectangle had a larger area
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
