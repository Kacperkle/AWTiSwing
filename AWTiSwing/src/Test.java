import Klawiatura.KeyTest;
import PierwszyProgram.PierwszyProgram;
import PobieranieWyswietlanieObrazow.RamkaObrazu;
import ProsteRysowanie.Rysowanie1;
import ProsteRysowanie.Rysowanie2;
import Przyciski.ActionFrame;
import RozkladElementow.RozkladElements;
import RozkladElementow.RozkladElements2;

import java.awt.*;

public class Test {
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PierwszyProgram();
                new RozkladElements();
                new RozkladElements2();
                new Rysowanie1();
                new Rysowanie2();
                new RamkaObrazu();
                new ActionFrame();
                new KeyTest();
                new Mysz.Frame();
                new PoleTekstowe.Frame();
            }
        });
    }
}

