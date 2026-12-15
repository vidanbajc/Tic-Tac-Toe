package client;

public class GameState {
    private char poslednjiSimbol;
    private String poslednjiIme;
    private int bodoviIgrac1;
    private int bodoviIgrac2;

    public GameState() {
        this.poslednjiSimbol = 'X';
        this.poslednjiIme = "";
        this.bodoviIgrac1 = 0;
        this.bodoviIgrac2 = 0;
    }

    public char getPoslednjiSimbol() {
        return poslednjiSimbol;
    }

    public void setPoslednjiSimbol(char poslednjiSimbol) {
        this.poslednjiSimbol = poslednjiSimbol;
    }

    public String getPoslednjiIme() {
        return poslednjiIme;
    }

    public void setPoslednjiIme(String poslednjiIme) {
        this.poslednjiIme = poslednjiIme;
    }

    public int getBodoviIgrac1() {
        return bodoviIgrac1;
    }

    public void setBodoviIgrac1(int bodoviIgrac1) {
        this.bodoviIgrac1 = bodoviIgrac1;
    }

    public int getBodoviIgrac2() {
        return bodoviIgrac2;
    }

    public void setBodoviIgrac2(int bodoviIgrac2) {
        this.bodoviIgrac2 = bodoviIgrac2;
    }
    
    
}
