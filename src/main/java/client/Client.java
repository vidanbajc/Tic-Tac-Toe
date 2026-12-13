package client;

import enums.Protocol;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private char poslednjiSimbol;
    private String poslednjiIme;
    private int bodoviIgrac1;
    private int bodoviIgrac2;
    
    public Client(String host, int port) throws IOException{
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }
    
    public Protocol odigrajPotez(int x, int y) {
        try {
            out.println(x + "," + y);
            String[] odgovor = in.readLine().split(" ");
            poslednjiIme = odgovor[1];
            poslednjiSimbol = odgovor[2].charAt(0);
            bodoviIgrac1 = Integer.parseInt(odgovor[3]);
            bodoviIgrac2 = Integer.parseInt(odgovor[4]);
            return Protocol.valueOf(odgovor[0]);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getPoslednjiIme() {
        return poslednjiIme;
    }
    
    public char getPoslednjiSimbol() {
        return poslednjiSimbol;
    }

    public int getBodoviIgrac1() {
        return bodoviIgrac1;
    }

    public int getBodoviIgrac2() {
        return bodoviIgrac2;
    }

    public void zatvori() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
