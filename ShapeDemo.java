/*
 * Practical session 4 - AM25417406 Object-Oriented Programming with Java
 * Shape superclass with Circle, Rectangle and Triangle subclasses that override
 * area() and toString(). Runtime polymorphism demonstrated via Shape[] array.
 */

abstract class Shape {
    private final String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    // Abstract method: every concrete shape must provide its own area
    public abstract double area();

    @Override
    public String toString() {
        return String.format("%s (area = %.2f)", name, area());
    }
}

class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        super("Circle");
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return String.format("Circle{radius=%.2f} -> area=%.2f", radius, area());
    }
}

class Rectangle extends Shape {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        if (length <= 0 || width <= 0) throw new IllegalArgumentException("Length and width must be positive");
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return String.format("Rectangle{length=%.2f, width=%.2f} -> area=%.2f", length, width, area());
    }
}

class Triangle extends Shape {
    private final double base;
    private final double height;

    public Triangle(double base, double height) {
        super("Triangle");
        if (base <= 0 || height <= 0) throw new IllegalArgumentException("Base and height must be positive");
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return String.format("Triangle{base=%.2f, height=%.2f} -> area=%.2f", base, height, area());
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        // Array of Shape references holding different subclass objects
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Triangle(3.0, 8.0),
            new Circle(2.5),
            new Rectangle(10.0, 2.0)
        };

        System.out.println("=== Runtime Polymorphism: Shape[] processed uniformly ===\n");
        double total = 0.0;
        for (Shape s : shapes) {
            // The JVM dispatches area() and toString() to the actual object type at runtime
            System.out.println(s.toString());
            System.out.println("  getName() = " + s.getName() + ", class = " + s.getClass().getSimpleName());
            total += s.area();
        }

        System.out.println("\nTotal area of all shapes: " + String.format("%.2f", total));
        System.out.println("\nExplanation: the same Shape reference calls different overridden");
        System.out.println("methods depending on the actual object (Circle/Rectangle/Triangle).");
        System.out.println("This is runtime (dynamic) polymorphism via method overriding.");
    }
}
