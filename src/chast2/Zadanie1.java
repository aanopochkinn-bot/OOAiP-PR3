package chast2;

// ПР3, часть 2, задание 1: какие обращения к классу F правильные?
//
// ОТВЕТ:
//   1. f.i          – можно
//   2. f.s          – можно
//   3. f.imethod()  – можно
//   4. f.smethod()  – можно
//   5. F.i          – НЕЛЬЗЯ (i есть только у объекта, а не у класса)
//   6. F.s          – можно
//   7. F.imethod()  – НЕЛЬЗЯ (обычный метод вызывается только через объект)
//   8. F.smethod()  – можно
public class Zadanie1 {

    static class F {
        int i;              // обычное поле – своё у каждого объекта
        static String s;    // static-поле – одно на весь класс

        void imethod() { System.out.println("imethod – обычный метод"); }
        static void smethod() { System.out.println("smethod – static-метод"); }
    }

    public static void main(String[] args) {
        F f = new F();
        System.out.println(f.i);    // 1
        System.out.println(f.s);    // 2
        f.imethod();                // 3
        f.smethod();                // 4
        // System.out.println(F.i); // 5 – ошибка компиляции
        System.out.println(F.s);    // 6
        // F.imethod();             // 7 – ошибка компиляции
        F.smethod();                // 8
    }
}
