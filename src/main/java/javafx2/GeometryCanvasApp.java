package javafx2;

import exceptions.InvalidDimensionException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeometryCanvasApp extends Application {

    private static final double CANVAS_WIDTH = 800;
    private static final double CANVAS_HEIGHT = 550;

    private final List<DrawableFigure> figures = new ArrayList<>();
    private final Random random = new Random();

    private Canvas canvas;
    private GraphicsContext gc;

    private DrawableFigure draggingFigure = null;
    private double dragOffsetX;
    private double dragOffsetY;

    @Override
    public void start(Stage stage) {
        canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        gc = canvas.getGraphicsContext2D();

        Button circleBtn = new Button("Нарисовать круг");
        circleBtn.setOnAction(e -> addRandomCircle());

        Button rectBtn = new Button("Нарисовать прямоугольник");
        rectBtn.setOnAction(e -> addRandomRectangle());

        Button clearBtn = new Button("Очистить");
        clearBtn.setOnAction(e -> {
            figures.clear();
            draggingFigure = null;
            redraw();
        });

        Label hint = new Label("ЛКМ — перетащить фигуру, ПКМ — сменить цвет");

        HBox controls = new HBox(10, circleBtn, rectBtn, clearBtn, hint);
        controls.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(controls);
        root.setCenter(canvas);

        setupMouseEvents();

        stage.setTitle("JavaFX 2 — Геометрические фигуры на холсте");
        stage.setScene(new Scene(root, CANVAS_WIDTH, CANVAS_HEIGHT + 60));
        stage.setResizable(false);
        stage.show();

        redraw();
    }

    private void addRandomCircle() {
        try {
            double radius = 15 + random.nextDouble() * 45; // 15..60
            Circle circle = new Circle(radius);
            double x = random.nextDouble() * (CANVAS_WIDTH - radius * 2);
            double y = random.nextDouble() * (CANVAS_HEIGHT - radius * 2);
            Color color = randomColor();
            figures.add(new DrawableFigure(circle, x, y, color));
            redraw();
        } catch (InvalidDimensionException e) {
            e.printStackTrace();
        }
    }

    private void addRandomRectangle() {
        try {
            double w = 30 + random.nextDouble() * 80; // 30..110
            double h = 30 + random.nextDouble() * 80;
            Rectangle rect = new Rectangle(w, h);
            double x = random.nextDouble() * (CANVAS_WIDTH - w);
            double y = random.nextDouble() * (CANVAS_HEIGHT - h);
            Color color = randomColor();
            figures.add(new DrawableFigure(rect, x, y, color));
            redraw();
        } catch (InvalidDimensionException e) {
            e.printStackTrace();
        }
    }

    private Color randomColor() {
        return Color.color(
                random.nextDouble(),
                random.nextDouble(),
                random.nextDouble(),
                0.85
        );
    }

    private void setupMouseEvents() {
        // Нажатие кнопки мыши
        canvas.setOnMousePressed(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                // Ищем фигуру сверху вниз (последний элемент списка — самый верхний)
                for (int i = figures.size() - 1; i >= 0; i--) {
                    DrawableFigure fig = figures.get(i);
                    if (fig.contains(event.getX(), event.getY())) {
                        // Поднимаем фигуру на первый план, сохраняя порядок остальных
                        figures.remove(i);
                        figures.add(fig);

                        draggingFigure = fig;
                        dragOffsetX = event.getX() - fig.getX();
                        dragOffsetY = event.getY() - fig.getY();
                        redraw();
                        break;
                    }
                }
            } else if (event.getButton() == MouseButton.SECONDARY) {
                // Правая кнопка — меняем цвет верхней из задетых фигур
                for (int i = figures.size() - 1; i >= 0; i--) {
                    DrawableFigure fig = figures.get(i);
                    if (fig.contains(event.getX(), event.getY())) {
                        fig.setColor(randomColor());
                        redraw();
                        break;
                    }
                }
            }
        });

        // Перетаскивание
        canvas.setOnMouseDragged(event -> {
            if (draggingFigure != null) {
                double newX = event.getX() - dragOffsetX;
                double newY = event.getY() - dragOffsetY;

                // Ограничиваем в пределах холста
                newX = Math.max(0, Math.min(newX, CANVAS_WIDTH - draggingFigure.getWidth()));
                newY = Math.max(0, Math.min(newY, CANVAS_HEIGHT - draggingFigure.getHeight()));

                draggingFigure.setPosition(newX, newY);
                redraw();
            }
        });

        // Отпускание кнопки мыши
        canvas.setOnMouseReleased(event -> draggingFigure = null);
    }

    private void redraw() {
        gc.clearRect(0, 0, CANVAS_WIDTH, CANVAS_HEIGHT);
        for (DrawableFigure fig : figures) {
            fig.draw(gc);
        }
    }
}