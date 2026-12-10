package chast2;

// ПР3, часть 2, задание 3: найти и исправить ошибки.
//
// ОШИБКИ в исходной программе:
//   1) main – static, а вызывал method1() – обычный метод. Из static нельзя вызвать обычный метод без объекта.
//   2) method2 был static, а брал поле c – обычное поле. Та же проблема.
// ИСПРАВЛЕНИЕ: в main создаём объект и вызываем метод через него; у method2 убираем static.
//
// ОТВЕТЫ на вопросы:
//   Можно ли из static-метода вызвать обычный метод? Только через объект: obj.method().
//   Можно ли из обычного метода вызвать static-метод? Да, всегда.
public class Zadanie3 {

    static class Circle {
        double radius = 1;
        double getArea() { return radius * radius * Math.PI; }
    }

    Circle c = new Circle();

    public static void main(String[] args) {
        Zadanie3 obj = new Zadanie3();   // ИСПРАВЛЕНИЕ: создали объект
        obj.method1();
    }

    public void method1() {
        method2();
    }

    public void method2() {              // ИСПРАВЛЕНИЕ: убрали static
        System.out.println("What is area " + c.getArea());
    }
}
