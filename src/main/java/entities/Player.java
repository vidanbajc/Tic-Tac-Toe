package entities;

public class Player {
    private String ime;
    private char simbol;
    private int bodovi;

    public Player(String ime, char simbol) {
        this.ime = ime;
        this.simbol = simbol;
        this.bodovi = 0;
    }

    public String getIme() {
        return ime;
    }

    public char getSimbol() {
        return simbol;
    }

    public int getBodovi() {
        return bodovi;
    }

    public void uvecajBodove() {
        bodovi++;
    }
    
    public Move napraviPotez(int x, int y){
        return new Move(x, y, simbol);
    }
}
