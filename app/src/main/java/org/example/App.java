package org.example;

public class App {
  public static void main(String[] args) {
    Shape c = new Circle(5);
    System.out.println("Circle area: " + c.getArea());
    System.out.println("Circle perimeter: " + c.getPerimeter());

    Rectangle r = new Rectangle(4, 6);
    System.out.println("Rectangle area: " + r.getArea());
    System.out.println("Rectangle perimeter: " + r.getPerimeter());
    System.out.println("Rectangle sides: " + r.numberOfSides());

    Square s = new Square(4);
    System.out.println("Square area: " + s.getArea());
    System.out.println("Square perimeter: " + s.getPerimeter());
    System.out.println("Square sides: " + s.numberOfSides());

    RightTriangle rt = new RightTriangle(3, 4);
    System.out.println("RightTriangle area: " + rt.getArea());
    System.out.println("RightTriangle perimeter: " + rt.getPerimeter());
    System.out.println("RightTriangle sides: " + rt.numberOfSides());

    IsoscelesRightTriangle irt = new IsoscelesRightTriangle(5);
    System.out.println("IsoscelesRightTriangle area: " + irt.getArea());
    System.out.println("IsoscelesRightTriangle perimeter: " + irt.getPerimeter());
    System.out.println("IsoscelesRightTriangle sides: " + irt.numberOfSides());
  }
}
