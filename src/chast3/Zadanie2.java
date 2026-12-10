package chast3;

import javax.swing.*;
import java.awt.*;

// ПР3, часть 3, задание 2: выбор страны в JComboBox, под ним – информация о стране.
public class Zadanie2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hello Swing");
        frame.setLayout(new FlowLayout());

        String[] countries = {"Australia", "China", "England", "Russia"};
        JComboBox<String> box = new JComboBox<>(countries);   // выпадающий список
        JLabel info = new JLabel("Выберите страну");

        // при выборе пункта меняем текст надписи
        box.addActionListener(e -> {
            String country = (String) box.getSelectedItem();
            if (country.equals("Australia")) info.setText("Australia: столица Канберра");
            if (country.equals("China"))     info.setText("China: столица Пекин");
            if (country.equals("England"))   info.setText("England: столица Лондон");
            if (country.equals("Russia"))    info.setText("Russia: столица Москва");
        });

        frame.add(box);
        frame.add(info);
        frame.setSize(300, 120);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
