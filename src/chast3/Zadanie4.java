package chast3;

import javax.swing.*;
import java.awt.*;

// ПР3, часть 3, задание 4: калькулятор с кнопками 0-9, + - * / . =
public class Zadanie4 {

    static JTextField display = new JTextField("0");
    static double first = 0;          // первое число
    static String operation = "";     // какое действие нажали
    static boolean newNumber = true;  // следующая цифра начинает новое число

    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 24));

        JPanel keys = new JPanel(new GridLayout(4, 4));   // сетка 4 на 4
        String[] labels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };
        for (String label : labels) {
            JButton button = new JButton(label);
            button.addActionListener(e -> press(label));  // у всех кнопок один обработчик
            keys.add(button);
        }

        frame.add(display, BorderLayout.NORTH);
        frame.add(keys, BorderLayout.CENTER);
        frame.setSize(280, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static void press(String key) {
        if ("0123456789.".contains(key)) {               // цифра или точка
            if (newNumber) {
                display.setText(key);                    // начинаем новое число
                newNumber = false;
            } else {
                display.setText(display.getText() + key); // дописываем
            }
        } else if (key.equals("=")) {
            calculate();
            operation = "";
        } else {                                         // + - * /
            calculate();                                 // если уже было действие – досчитать
            operation = key;
        }
    }

    static void calculate() {
        try {
            double second = Double.parseDouble(display.getText());
            if (operation.equals("+")) first = first + second;
            else if (operation.equals("-")) first = first - second;
            else if (operation.equals("*")) first = first * second;
            else if (operation.equals("/")) first = first / second;
            else first = second;                         // действия не было – просто запоминаем
            display.setText(String.valueOf(first));
        } catch (NumberFormatException e) {              // например, ввели "1.2.3"
            display.setText("Ошибка");
            first = 0;
        }
        newNumber = true;
    }
}
