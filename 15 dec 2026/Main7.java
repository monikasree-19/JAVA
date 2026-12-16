import java.util.ArrayList;

abstract class Shape {

    String name;

    // Constructor
    Shape(String name) {
        this.name = name;
    }

    // Abstract method
    abstract double area();
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {

        super("Circle");
        this.radius = radius;
    }

    // Overriding area method
    double area() {

        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length;
    double breadth;

    Rectangle(double length, double breadth) {

        super("Rectangle");

        this.length = length;
        this.breadth = breadth;
    }

    // Overriding area method
    double area() {

        return length * breadth;
    }
}

class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {

        super("Triangle");

        this.base = base;
        this.height = height;
    }

    // Overriding area method
    double area() {

        return 0.5 * base * height;
    }
}

public class Main7 {

    public static void main(String[] args) {

        // Creating ArrayList
        ArrayList<Shape> shapes = new ArrayList<>();

        // Adding different shape objects
        shapes.add(new Circle(5));

        shapes.add(new Rectangle(10, 5));

        shapes.add(new Triangle(8, 6));

        double largestArea = 0;
        String largestShape = "";

        System.out.println("--- Shape Areas ---");

        // Display areas
        for (Shape s : shapes) {

            double a = s.area();

            System.out.println(s.name + " Area: " + a);

            // Finding largest area
            if (a > largestArea) {

                largestArea = a;
                largestShape = s.name;
            }
        }

        System.out.println("\n--- Largest Area ---");

        System.out.println("Shape: " + largestShape);

        System.out.println("Largest Area: " + largestArea);
    }
}