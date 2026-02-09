public class Triangle extends Shape{

    //Properties of a Triangle.
    private double sideA;
    private double sideB;
    private double sideC;

    //Constructors:
    public Triangle() {
    }
    public Triangle(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    public Triangle(double perimeter, double area, double sideA, double sideB, double sideC) {
        this.perimeter = perimeter;
        this.area = area;
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    //Getters and Setters for base and height.
    public double getSideA() {
        return sideA;
    }
    public void setSideA(double sideA) {
        this.sideA = sideA;
    }
    public double getSideB() {
        return sideB;
    }
    public void setSideB(double sideB) {
        this.sideB = sideB;
    }
    public double getSideC() {
        return sideC;
    }
    public void setSideC(double sideC) {
        this.sideC = sideC;
    }

    //Method to calculate Perimeter of a triangle.
    public double calcPerimeter(){
        return (sideA + sideB + sideC);
    }

    //Methods to calculate Area of a triangle.
    public double calcArea(){
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s- sideB) * (s - sideC));
    }
}