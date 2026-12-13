package server;

import entities.Game;
import enums.Protocol;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final Game game;
    private BufferedReader in;
    private PrintWriter out;
    
    public ClientHandler(Socket socket, Game game) {
        this.socket = socket;
        this.game = game;
    }

    @Override
    public void run() {
        try{
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            
            String koordinate;
            
            while((koordinate = in.readLine()) != null){
                String[] xy = koordinate.split(",");
                
                int x = Integer.parseInt(xy[0]);
                int y = Integer.parseInt(xy[1]);
                
                String ime;
                Protocol rezultat;
                char simbol;
                int bodoviIgrac1, bodoviIgrac2;
                
                synchronized (game) {
                    ime = game.getIgracNaPotezu().getIme();
                    simbol = game.getIgracNaPotezu().getSimbol();
                    rezultat = game.odigrajPotez(x, y);
                    bodoviIgrac1 = game.getIgrac1().getBodovi();
                    bodoviIgrac2 = game.getIgrac2().getBodovi();
                }
                
                out.println(rezultat + " " + ime + " " + simbol + " " + bodoviIgrac1 + " " + bodoviIgrac2);
            }
            
        } catch (IOException ex) {
            System.getLogger(ClientHandler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                if (in != null) in.close();
                if (out != null) out.close();
                if (socket != null && !socket.isClosed()) socket.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
