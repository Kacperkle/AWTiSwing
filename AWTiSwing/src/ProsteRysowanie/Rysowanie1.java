package ProsteRysowanie;

import javax.swing.JFrame;
import javax.swing.JPanel;

    public class Rysowanie1 extends JFrame {
        public Rysowanie1() {
            super("Rysowanie");
            JPanel panel = new MyPanel1();

            add(panel);

            pack();
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }
    }

