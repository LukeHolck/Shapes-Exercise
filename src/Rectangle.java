public class Rectangle extends Shape{

    //Properties of a rectangle.
    private double length;
    private double width;

    //Constructors:
    public Rectangle() {
    }
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    public Rectangle(double perimeter, double area, double length, double width) {
        this.perimeter = perimeter;
        this.area = area;
        this.length = length;
        this.width = width;
    }

    //Getters and Setters for length and width.
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    //Methods to calculate Area and Perimeter of a rectangle.
    public double calcArea(){
        return length * width;
    }
    public double calcPerimeter(){
        return (2 * length) + (2 * width);
    }
}
