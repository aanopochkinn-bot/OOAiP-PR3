package chast3;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

// ПР3, часть 3, задание 3: окно с меню (Файл, Правка, Справка), двумя кнопками и текстовым полем.
public class Zadanie3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Меню");
        JTextArea text = new JTextArea();          // большое поле для текста

        // ---- меню ----
        JMenuBar bar = new JMenuBar();             // полоска меню сверху

        JMenu file = new JMenu("Файл");
        JMenuItem save = new JMenuItem("Сохранить");
        JMenuItem exit = new JMenuItem("Выйти");
        file.add(save);
        file.add(exit);

        JMenu edit = new JMenu("Правка");
        JMenuItem copy = new JMenuItem("Копировать");
        JMenuItem cut = new JMenuItem("Вырезать");
        JMenuItem paste = new JMenuItem("Вставить");
        edit.add(copy);
        edit.add(cut);
        edit.add(paste);

        JMenu help = new JMenu("Справка");
        JMenuItem about = new JMenuItem("О программе");
        help.add(about);

        bar.add(file);
        bar.add(edit);
        bar.add(help);
        frame.setJMenuBar(bar);

        // ---- что делают пункты меню ----
        save.addActionListener(e -> {
            try (FileWriter writer = new FileWriter("text.txt")) {
                writer.write(text.getText());
                JOptionPane.showMessageDialog(frame, "Сохранено в text.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Не удалось сохранить");
            }
        });
        exit.addActionListener(e -> System.exit(0));
        copy.addActionListener(e -> text.copy());
        cut.addActionListener(e -> text.cut());
        paste.addActionListener(e -> text.paste());
        about.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Практическая работа 3"));

        // ---- две кнопки ----
        JPanel buttons = new JPanel(new GridLayout(1, 2));
        JButton button1 = new JButton("Кнопка 1");
        JButton button2 = new JButton("Кнопка 2");
        button1.addActionListener(e -> text.append("Нажата кнопка 1\n"));
        button2.addActionListener(e -> text.setText(""));   // очистить
        buttons.add(button1);
        buttons.add(button2);

        frame.add(buttons, BorderLayout.NORTH);
        frame.add(new JScrollPane(text), BorderLayout.CENTER);   // текст с прокруткой
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
