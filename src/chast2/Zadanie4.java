package chast2;

import java.util.Date;

// ПР3, часть 2, задание 4: найти ошибку.
//
// ОШИБКА: new Date[10] создаёт 10 ПУСТЫХ ячеек (в каждой null), а не 10 дат.
//         dates[0].toString() – вызов метода у null -> NullPointerException.
// ИСПРАВЛЕНИЕ: положить в каждую ячейку new Date().
public class Zadanie4 {
    public static void main(String[] args) {
        Date[] dates = new Date[10];
        System.out.println("Сначала в ячейке: " + dates[0]);   // null

        for (int i = 0; i < dates.length; i++) {
            dates[i] = new Date();                             // ИСПРАВЛЕНИЕ
        }
        System.out.println(dates[0].toString());               // теперь работает
    }
}
