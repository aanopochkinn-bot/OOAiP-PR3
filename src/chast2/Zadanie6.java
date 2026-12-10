package chast2;

import java.util.Random;

// ПР3, часть 2, задание 6: класс StopWatch (секундомер) и замер сортировки 100 000 чисел.
//
// UML:
//   StopWatch
//   - startTime: long
//   - endTime: long
//   + StopWatch()
//   + getStartTime(): long
//   + getEndTime(): long
//   + start(): void
//   + stop(): void
//   + getElapsedTime(): long
public class Zadanie6 {

    static class StopWatch {
        private long startTime;
        private long endTime;

        StopWatch() { startTime = System.currentTimeMillis(); }   // текущее время в мс

        long getStartTime() { return startTime; }
        long getEndTime() { return endTime; }
        void start() { startTime = System.currentTimeMillis(); }
        void stop() { endTime = System.currentTimeMillis(); }
        long getElapsedTime() { return endTime - startTime; }     // сколько прошло
    }

    public static void main(String[] args) {
        int[] numbers = new int[100000];
        Random r = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = r.nextInt(1000000);
        }

        StopWatch watch = new StopWatch();
        watch.start();
        selectionSort(numbers);
        watch.stop();
        System.out.println("Сортировка 100 000 чисел заняла " + watch.getElapsedTime() + " мс");
    }

    // сортировка выбором: ищем минимум и ставим его в начало
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) min = j;
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
    }
}
