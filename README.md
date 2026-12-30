# OOP Practical 4 — Shape Inheritance and Runtime Polymorphism (AM25417406)

## Aim
Develop a Shape superclass with Circle, Rectangle and Triangle subclasses that
override `area()` and `toString()`, and demonstrate runtime polymorphism by
processing an array of shapes.

## Design
- `Shape` (abstract): holds `name`, declares `abstract double area()`, and provides
  `getName()`.
- `Circle` extends `Shape`: field `radius`, `area() = PI * r * r`.
- `Rectangle` extends `Shape`: fields `length,width`, `area() = length * width`.
- `Triangle` extends `Shape`: fields `base,height`, `area() = 0.5 * base * height`.
- Each subclass overrides `area()` and `toString()` with its own formula/format.

## Runtime Polymorphism
```java
Shape[] shapes = { new Circle(5), new Rectangle(4,6), new Triangle(3,8), ... };
for (Shape s : shapes) { System.out.println(s); s.area(); }
```
The reference type is `Shape`, but the actual object type differs per element.
At runtime the JVM performs **dynamic method dispatch** (virtual method invocation)
and calls the overriding method of the real object. This is runtime polymorphism.

## How to compile and run
```bat
javac ShapeDemo.java
java ShapeDemo
```

## Files
- `ShapeDemo.java`, `output.txt`, `screenshots/`
