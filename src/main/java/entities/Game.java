package entities;

import enums.Protocol;
import logic.GameLogic;

public class Game  implements GameLogic{
    private Player igrac1;
    private Player igrac2;
    private Player igracNaPotezu;
    private int[][] tabla;

    public Game(Player igrac1, Player igrac2){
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

    public void setTabla(Move potez) {
        this.tabla[potez.getX()][potez.getY()] = potez.getSimbolValue();
        //return String.valueOf(igracNaPotezu.getSimbol());
    }

    public void setIgracNaPotezu() {
        igracNaPotezu = (igracNaPotezu == igrac1) ? igrac2 : igrac1;
    }
    
    @Override
    public Protocol odigrajPotez(int x, int y) {
        if (zauzetoPolje(x, y)) {
            return Protocol.INVALID;
        }

        Move potez = getIgracNaPotezu().napraviPotez(x, y);
        setTabla(potez);
        
        if (proveriPobedu()) {
            igracNaPotezu.uvecajBodove();
            igracNaPotezu = igrac1;
            ocistiZauzete();
            return Protocol.WIN;
        }
        if (proveriNereseno()) {
            igracNaPotezu = igrac1;
            ocistiZauzete();
            return Protocol.DRAW;
        }
        
        setIgracNaPotezu();
        return Protocol.VALID;
    }
    
    @Override
    public boolean zauzetoPolje(int x, int y) {
        return tabla[x][y] != 0;
    }
    
    @Override
    public boolean proveriPobedu() {
        for (int i = 0; i < 3; i++) {
            if (tabla[i][0] != 0 &&
                tabla[i][0] == tabla[i][1] &&
                tabla[i][1] == tabla[i][2]) {
                return true;
            }

            if (tabla[0][i] != 0 &&
                tabla[0][i] == tabla[1][i] &&
                tabla[1][i] == tabla[2][i]) {
                return true;
            }
        }

        if (tabla[0][0] != 0 &&
            tabla[0][0] == tabla[1][1] &&
            tabla[1][1] == tabla[2][2]) {
            return true;
        }

        if (tabla[0][2] != 0 &&
            tabla[0][2] == tabla[1][1] &&
            tabla[1][1] == tabla[2][0]) {
            return true;
        }

        return false;
    }
    
    @Override
    public boolean proveriNereseno(){
        for (int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++){
                if (tabla[i][j] == 0) return false;
            }
        }
        return true;
    }
    
    public void ocistiZauzete(){
        for (int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++){
                tabla[i][j] = 0;
            }
        }
    }
}
