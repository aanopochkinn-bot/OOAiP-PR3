package chast1;

import javax.swing.*;

// ПР3, часть 1, задание 3: окно с картинкой, путь к которой передаётся аргументом командной строки.
// Если аргумент не передали – берём картинку images/picture.png из папки проекта.
public class Zadanie3 {
    public static void main(String[] args) {
        String path = "images/picture.png";
        if (args.length > 0) {
            path = args[0];                    // путь из аргументов командной строки
        }

        JFrame frame = new JFrame("Картинка");
        frame.add(new JLabel(new ImageIcon(path)));   // JLabel умеет показывать картинку
        frame.pack();                                 // размер окна = размер картинки
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
