package ProsteRysowanie;

import javax.swing.*;

public class Rysowanie2 extends JFrame {
    public Rysowanie2() {
        super("Rysowanie");
        JPanel panel = new MyPanel2();

        add(panel);

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

