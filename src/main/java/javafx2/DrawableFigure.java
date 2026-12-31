package javafx2;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class DrawableFigure {
    private final Figure figure;
    private double x;
    private double y;
    private Color color;

    public DrawableFigure(Figure figure, double x, double y, Color color) {
        this.figure = figure;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public Figure getFigure() {
        return figure;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public double getWidth() {
        if (figure instanceof Circle c) {
            return c.getRadius() * 2;
        }
        if (figure instanceof Rectangle r) {
            return r.getWidth();
        }
        return 0;
    }

    public double getHeight() {
        if (figure instanceof Circle c) {
            return c.getRadius() * 2;
        }
        if (figure instanceof Rectangle r) {
            return r.getHeight();
        }
        return 0;
    }

    public boolean contains(double px, double py) {
        if (figure instanceof Circle c) {
            double cx = x + c.getRadius();
            double cy = y + c.getRadius();
            double dx = px - cx;
            double dy = py - cy;
            return dx * dx + dy * dy <= c.getRadius() * c.getRadius();
        }
        if (figure instanceof Rectangle) {
            return px >= x && px <= x + getWidth()
                    && py >= y && py <= y + getHeight();
        }
        return false;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1.0);

        if (figure instanceof Circle c) {
            double d = c.getRadius() * 2;
            gc.fillOval(x, y, d, d);
            gc.strokeOval(x, y, d, d);
        } else if (figure instanceof Rectangle r) {
            gc.fillRect(x, y, r.getWidth(), r.getHeight());
            gc.strokeRect(x, y, r.getWidth(), r.getHeight());
        }
    }
}