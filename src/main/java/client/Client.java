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
    
    public Client(String host, int port) throws IOException{
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }
    
    public Protocol odigrajPotez(int x, int y) {
        try {
            out.println(x + "," + y);
            String[] odgovor = in.readLine().split(" ");
            poslednjiSimbol = odgovor[2].charAt(0);
            poslednjiIme = odgovor[1];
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

    public void zatvori() {
        try { socket.close(); } catch (IOException ignored) {}
    }
}
