package chast3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// ПР3, часть 3, задание 1: калькулятор для двух чисел (+ - * /).
public class Zadanie1 {

    static JTextField field1 = new JTextField(8);   // первое число
    static JTextField field2 = new JTextField(8);   // второе число

    public static void main(String[] args) {
        JFrame frame = new JFrame("Калькулятор");
        frame.setLayout(new FlowLayout());

        JButton plus = new JButton("+");
        JButton minus = new JButton("-");
        JButton mult = new JButton("*");
        JButton div = new JButton("/");

        // обработчик через анонимный класс, как в методичке
        plus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate("+");
            }
        });
        minus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate("-");
            }
        });
        mult.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate("*");
            }
        });
        div.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate("/");
            }
        });

        frame.add(field1);
        frame.add(field2);
        frame.add(plus);
        frame.add(minus);
        frame.add(mult);
        frame.add(div);

        frame.setSize(250, 130);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static void calculate(String op) {
        try {
            double a = Double.parseDouble(field1.getText());   // текст -> число
            double b = Double.parseDouble(field2.getText());
            double result = 0;
            if (op.equals("+")) result = a + b;
            if (op.equals("-")) result = a - b;
            if (op.equals("*")) result = a * b;
            if (op.equals("/")) {
                if (b == 0) {
                    JOptionPane.showMessageDialog(null, "На ноль делить нельзя");
                    return;
                }
                result = a / b;
            }
            JOptionPane.showMessageDialog(null, "Ответ: " + result);
        } catch (NumberFormatException ex) {                   // ввели не число
            JOptionPane.showMessageDialog(null, "Введите два числа");
        }
    }
}
