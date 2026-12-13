package logic;

import enums.Protocol;

public interface GameLogic {
    Protocol odigrajPotez(int x, int y);
    boolean zauzetoPolje(int x, int y);
    boolean proveriPobedu();
    boolean proveriNereseno();
}