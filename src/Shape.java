public abstract class Shape {

    // Properties of all 2D shapes.
    protected double perimeter;
    protected double area;

    //Getters and Setters for perimeter and area.
    public double getPerimeter() {
        return perimeter;
    }
    public void setPerimeter(double perimeter){
        this.perimeter = perimeter;
    }
    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }

    public abstract double calcPerimeter();
    public abstract double calcArea();
}