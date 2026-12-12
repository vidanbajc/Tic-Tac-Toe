package entities;

public class Game {
    private Player igrac1;
    private Player igrac2;
    private Player igracNaPotezu;
    private int[][] tabla;

    public Game(Player igrac1, Player igrac2) {
        this.igrac1 = igrac1;
        this.igrac2 = igrac2;
        this.igracNaPotezu = igrac1;
        this.tabla = new int[3][3];
    }

    public int[][] getTabla() {
        return tabla;
    }

    public Player getIgrac1() {
        return igrac1;
    }

    public Player getIgrac2() {
        return igrac2;
    }

    public Player getIgracNaPotezu() {
        return igracNaPotezu;
    }

    public String setTabla(Move potez) {
        this.tabla[potez.getX()][potez.getY()] = potez.getSimbolValue();
        return String.valueOf(igracNaPotezu.getSimbol());
    }

    public void setIgracNaPotezu() {
        igracNaPotezu = (igracNaPotezu == igrac1) ? igrac2 : igrac1;
    }
}
