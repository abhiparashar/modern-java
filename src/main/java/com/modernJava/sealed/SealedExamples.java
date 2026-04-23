package com.modernJava.sealed;

// Sealed classes restrict which classes can extend/implement them
public class SealedExamples {

    sealed interface Shape permits Circle, Rectangle, Triangle {}

    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    static double area(Shape shape) {
        return switch (shape) {
            case Circle c        -> Math.PI * c.radius() * c.radius();
            case Rectangle r     -> r.width() * r.height();
            case Triangle t      -> 0.5 * t.base() * t.height();
        };
    }

    sealed interface Expr permits Num, Add, Mul {}
    record Num(int value) implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Mul(Expr left, Expr right) implements Expr {}

    static int eval(Expr expr) {
        return switch (expr) {
            case Num(int v)          -> v;
            case Add(var l, var r)   -> eval(l) + eval(r);
            case Mul(var l, var r)   -> eval(l) * eval(r);
        };
    }

    public static void main(String[] args) {
        System.out.printf("Circle area: %.2f%n", area(new Circle(5)));
        System.out.printf("Rectangle area: %.2f%n", area(new Rectangle(4, 6)));
        System.out.printf("Triangle area: %.2f%n", area(new Triangle(3, 8)));

        // (2 + 3) * 4
        Expr expr = new Mul(new Add(new Num(2), new Num(3)), new Num(4));
        System.out.println("(2+3)*4 = " + eval(expr));
    }
}
