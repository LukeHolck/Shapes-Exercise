public class Circle extends Shape{

    //Property of a circle.
    private double radius;

    //Default Constructor.
    public Circle() {
    }

    //Constructor for circle with radius.
    public Circle(double radius) {
        this.radius = radius;
    }

    //Constructor for circle with following parameters.
    public Circle(double perimeter, double area, double radius) {
        this.perimeter = perimeter;
        this.area = area;
        this.radius = radius;
    }

    //Getters and Setters for Radius.
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }

    //Methods to calculate Area and Perimeter of a circle.
    public double calcArea (){
        return Math.PI * Math.pow(radius, 2);
    }
    public double calcPerimeter (){
        return 2 * Math.PI * radius;
    }
}
