package chast1;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

// ПР3, часть 1, задание 2: окно с 20 случайными фигурами случайного цвета.
public class Zadanie2 extends JPanel {

    // Общий родитель всех фигур: цвет и позиция.
    static abstract class Shape {
        Color color;
        int x, y;

        Shape(Color color, int x, int y) {
            this.color = color;
            this.x = x;
            this.y = y;
        }

        abstract void draw(Graphics g);   // каждая фигура рисует себя по-своему
    }

    static class Circle extends Shape {
        Circle(Color color, int x, int y) { super(color, x, y); }

        void draw(Graphics g) {
            g.setColor(color);
            g.fillOval(x, y, 50, 50);       // круг
        }
    }

    static class Square extends Shape {
        Square(Color color, int x, int y) { super(color, x, y); }

        void draw(Graphics g) {
            g.setColor(color);
            g.fillRect(x, y, 50, 50);       // квадрат
        }
    }

    Shape[] shapes = new Shape[20];

    Zadanie2() {
        Random r = new Random();
        for (int i = 0; i < 20; i++) {
            Color color = new Color(r.nextInt(256), r.nextInt(256), r.nextInt(256)); // случайный цвет
            int x = r.nextInt(500);
            int y = r.nextInt(350);
            if (r.nextBoolean()) {
                shapes[i] = new Circle(color, x, y);
            } else {
                shapes[i] = new Square(color, x, y);
            }
        }
    }

    // Swing сам вызывает этот метод, когда окно надо нарисовать
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape s : shapes) {
            s.draw(g);                        // полиморфизм: вызовется draw нужной фигуры
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("20 фигур");
        frame.add(new Zadanie2());
        frame.setSize(600, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
