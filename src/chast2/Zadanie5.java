package chast2;

// ПР3, часть 2, задание 5: класс Circle со static-счётчиком и поиск самого большого круга.
public class Zadanie5 {

    static class Circle {
        double radius;
        static int numberOfObjects = 0;    // один счётчик на ВСЕ круги

        Circle() {
            this(1.0);                     // вызвать второй конструктор с радиусом 1
        }

        Circle(double radius) {
            this.radius = radius;
            numberOfObjects++;             // каждый новый круг +1
        }

        double getArea() {
            return radius * radius * Math.PI;
        }
    }

    public static void main(String[] args) {
        Circle[] circles = new Circle[5];
        for (int i = 0; i < 5; i++) {
            circles[i] = new Circle(Math.random() * 100);   // радиус от 0 до 100
            System.out.printf("Круг %d: радиус %.1f%n", i + 1, circles[i].radius);
        }

        Circle biggest = circles[0];
        for (Circle c : circles) {
            if (c.getArea() > biggest.getArea()) {
                biggest = c;                                // нашли больше – запомнили
            }
        }
        System.out.printf("Самый большой: радиус %.1f, площадь %.1f%n", biggest.radius, biggest.getArea());
        System.out.println("Всего создано кругов: " + Circle.numberOfObjects);
    }
}
