public class Main {
   public static void main(String[] args) {
        //Instantiates Circle objects.
        Circle c1 = new Circle(3.5);

        //Outputs area and perimeter of Circle.
        System.out.printf("Circle Area: %.1f\n", c1.calcArea());
        System.out.printf("Circle Perimeter: %.1f\n\n",c1.calcPerimeter());

        //Instantiates Rectangle object.
        Rectangle r1 = new Rectangle (4.5, 10.7);

       //Outputs area and perimeter of Rectangle.
        System.out.printf("Rectangle Area: %.1f\n", r1.calcArea());
        System.out.printf("Rectangle Perimeter: %.1f\n\n",r1.calcPerimeter());

        //Instantiates Triangle object.
        Triangle t1 = new Triangle (2, 3, 4);

       //Outputs area and perimeter of Triangle.
        System.out.printf("Triangle Area: %.1f\n", t1.calcArea());
        System.out.printf("Triangle Perimeter: %.1f\n",t1.calcPerimeter());
//
  }
}