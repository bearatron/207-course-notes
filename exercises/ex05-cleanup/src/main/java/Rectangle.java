public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area.
     * @return area
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     * @param factor
     */
    public void scale(double factor) {
      width *= factor;
      height *= factor;
    }

    /**
     * Check if this rectangle is larger than another.
     * @param other
     * @return whether this is larger than other
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
