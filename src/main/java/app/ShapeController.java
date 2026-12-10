package app;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapeController {
    @FXML
    private Canvas canvas;

    private GraphicsContext gc;
    private final Random random = new Random();

    // Класс для хранения фигуры
    private static class DrawableShape {
        double x, y, width, height;
        Color color;
        boolean isCircle;

        public DrawableShape(double x, double y, double width, double height, Color color, boolean isCircle) {
            this.x = x; this.y = y; this.width = width; this.height = height;
            this.color = color; this.isCircle = isCircle;
        }
    }

    private final List<DrawableShape> shapes = new ArrayList<>();
    private DrawableShape selectedShape = null;
    private double dragOffsetX, dragOffsetY;

    @FXML
    public void initialize() {
        gc = canvas.getGraphicsContext2D();

        // Обработка нажатия мыши
        canvas.setOnMousePressed(e -> {
            if (e.getButton() == MouseButton.PRIMARY) {
                // Ищем фигуру под курсором (с конца списка, т.к. они рисуются друг на друге)
                for (int i = shapes.size() - 1; i >= 0; i--) {
                    DrawableShape s = shapes.get(i);
                    if (e.getX() >= s.x && e.getX() <= s.x + s.width &&
                            e.getY() >= s.y && e.getY() <= s.y + s.height) {

                        selectedShape = s;
                        // Вытаскиваем фигуру на передний план (в конец списка)
                        shapes.remove(i);
                        shapes.add(selectedShape);

                        dragOffsetX = e.getX() - s.x;
                        dragOffsetY = e.getY() - s.y;
                        redraw();
                        break;
                    }
                }
            } else if (e.getButton() == MouseButton.SECONDARY) {
                // Правая кнопка мыши - меняем цвет
                for (int i = shapes.size() - 1; i >= 0; i--) {
                    DrawableShape s = shapes.get(i);
                    if (e.getX() >= s.x && e.getX() <= s.x + s.width &&
                            e.getY() >= s.y && e.getY() <= s.y + s.height) {
                        s.color = getRandomColor();
                        redraw();
                        break;
                    }
                }
            }
        });

        // Обработка перетаскивания
        canvas.setOnMouseDragged(e -> {
            if (selectedShape != null) {
                selectedShape.x = e.getX() - dragOffsetX;
                selectedShape.y = e.getY() - dragOffsetY;
                redraw();
            }
        });

        // Отпускание мыши
        canvas.setOnMouseReleased(e -> selectedShape = null);
    }

    @FXML
    public void addCircle() {
        // Случайные координаты, размер и цвет
        shapes.add(new DrawableShape(
                random.nextDouble() * (canvas.getWidth() - 100),
                random.nextDouble() * (canvas.getHeight() - 100),
                random.nextDouble() * 50 + 50, // ширина
                random.nextDouble() * 50 + 50, // высота
                getRandomColor(),
                true
        ));
        redraw();
    }

    @FXML
    public void addRectangle() {
        shapes.add(new DrawableShape(
                random.nextDouble() * (canvas.getWidth() - 100),
                random.nextDouble() * (canvas.getHeight() - 100),
                random.nextDouble() * 50 + 50,
                random.nextDouble() * 50 + 50,
                getRandomColor(),
                false
        ));
        redraw();
    }

    @FXML
    public void clearCanvas() {
        shapes.clear();
        redraw();
    }

    private Color getRandomColor() {
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    private void redraw() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Рисуем фигуры по порядку (первая в списке рисуется в самом низу)
        for (DrawableShape s : shapes) {
            gc.setFill(s.color);
            if (s.isCircle) {
                gc.fillOval(s.x, s.y, s.width, s.height);
            } else {
                gc.fillRect(s.x, s.y, s.width, s.height);
            }
        }
    }
}