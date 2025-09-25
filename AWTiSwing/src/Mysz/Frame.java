package Mysz;

import java.awt.EventQueue;
import javax.swing.JFrame;

public class Frame extends JFrame {
    public Frame() {
        super("MouseTest");

        add(new MouseTestPanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
}

