package logic;

import entities.Game;
import entities.Move;
import entities.Player;

public class GameLogic {
    private Game game;

    public GameLogic(Player igrac1, Player igrac2) {
        this.game = new Game(igrac1, igrac2);
    }
    
    public String odigrajPotez(int x, int y) {
        if (zauzetoPolje(x, y)) {
            System.out.println("Zauzeto polje!!!");
            return null;
        }

        Move potez = game.getIgracNaPotezu().napraviPotez(x, y);
        String simbol = game.setTabla(potez);
        game.setIgracNaPotezu();

        return simbol;
    }
    
    public boolean zauzetoPolje(int x, int y) {
        return game.getTabla()[x][y] == 1 || game.getTabla()[x][y] == -1;
    }
}
