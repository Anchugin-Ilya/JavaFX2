package geometry2d;

import exceptions.InvalidDimensionException;

import java.util.Locale;

public class Rectangle implements Figure {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) throws InvalidDimensionException {
        if (width <= 0 || height <= 0) {
            throw new InvalidDimensionException(
                    "Стороны прямоугольника должны быть > 0: width=" + width + ", height=" + height);
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT,
                "Rectangle{width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f}",
                width, height, area(), perimeter());
    }
}