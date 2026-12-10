package chast1;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

// ПР3, часть 1, задание 4: анимация из нескольких кадров.
// images/frames.png – одна длинная картинка, в ней 8 кадров подряд (прыгающий мяч).
public class Zadanie4 extends JPanel {

    BufferedImage[] frames = new BufferedImage[8];   // сюда положим 8 кадров
    int current = 0;                                 // номер кадра, который показываем

    Zadanie4() throws IOException {
        BufferedImage all = ImageIO.read(new File("images/frames.png"));
        int w = all.getWidth() / 8;                  // ширина одного кадра
        for (int i = 0; i < 8; i++) {
            frames[i] = all.getSubimage(i * w, 0, w, all.getHeight());   // вырезаем кадр i
        }

        // таймер каждые 100 мс переключает кадр и перерисовывает окно
        Timer timer = new Timer(100, e -> {
            current = (current + 1) % 8;             // 0,1,...,7, потом снова 0
            repaint();
        });
        timer.start();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(frames[current], 0, 0, null);
    }

    public static void main(String[] args) throws IOException {
        JFrame frame = new JFrame("Анимация");
        frame.add(new Zadanie4());
        frame.setSize(160, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
