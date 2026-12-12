package packageMain;

import entities.Player;
import gui.Interface;
import logic.GameLogic;

public class Main {

    public static void main(String[] args) {
        Player igrac1 = new Player("igrac1", 'X');
        Player igrac2 = new Player("igrac2", 'O');
        Interface app = new Interface(new GameLogic(igrac1, igrac2));
        app.setVisible(true);
    }
}
