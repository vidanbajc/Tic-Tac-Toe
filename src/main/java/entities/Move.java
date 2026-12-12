package entities;

public class Move {
    private int x;
    private int y;
    private char simbol;

    public Move(int x, int y, char simbol) {
        this.x = x;
        this.y = y;
        this.simbol = simbol;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSimbolValue() {
        return simbol == 'X' ? 1 : -1;
    }
}
