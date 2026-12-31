package geometry2d;

import exceptions.InvalidDimensionException;

import java.util.Locale;

public class Circle implements Figure {
    private final double radius;

    public Circle(double radius) throws InvalidDimensionException {
        if (radius <= 0) {
            throw new InvalidDimensionException("Радиус должен быть > 0: " + radius);
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT,
                "Circle{radius=%.2f, area=%.2f, perimeter=%.2f}",
                radius, area(), perimeter());
    }
}