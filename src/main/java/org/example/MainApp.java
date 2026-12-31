package org.example;

import javafx2.GeometryCanvasApp;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Button task1 = new Button("Задание 1 — Перекидыватель слов");
        task1.setOnAction(e -> openStage(new WordShifterApp(), "Перекидыватель слов", false));

        Button task2 = new Button("Задание 2 — Скрытие/показ виджетов");
        task2.setOnAction(e -> openStage(new VisibilityApp(), "Видимость виджетов", false));

        Button task3 = new Button("Задание 3 — Заказ в ресторане");
        task3.setOnAction(e -> openStage(new RestaurantApp(), "Ресторан", false));

        Button task4 = new Button("Задание 4 — Калькулятор");
        task4.setOnAction(e -> openStage(new CalculatorApp(), "Калькулятор", false));

        Button task5 = new Button("Задание 5 — Текстовый флаг");
        task5.setOnAction(e -> openStage(new TextFlagApp(), "Текстовый флаг", true));

        root.getChildren().addAll(task1, task2, task3, task4, task5);

        Button fx2 = new Button("JavaFX 2 — Геометрические фигуры");
        fx2.setOnAction(e -> openStage(new GeometryCanvasApp(), "Геометрические фигуры", false));
        root.getChildren().add(fx2);

        primaryStage.setTitle("JavaFX — Лабораторная работа");
        primaryStage.setScene(new Scene(root, 360, 260));
        primaryStage.show();
    }

    private void openStage(Application app, String title, boolean resizable) {
        try {
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setResizable(resizable);
            app.start(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}