package chast2;

// ПР3, часть 2, задание 2: какие методы должны быть static?
//
// ОТВЕТ:
//   main      – static (так требует Java: запускается без объекта)
//   factorial – static (считает только по n, поля объекта ему не нужны)
//   getCount  – НЕ static (возвращает поле count конкретного объекта)
public class Zadanie2 {

    int count;

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));   // static – вызываем без объекта

        Zadanie2 t = new Zadanie2();
        t.count = 3;
        System.out.println("count = " + t.getCount()); // обычный метод – через объект
    }

    public int getCount() {
        return count;
    }

    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }
}
