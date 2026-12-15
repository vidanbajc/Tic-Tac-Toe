package server;

import entities.Game;
import entities.Player;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server implements Runnable{
    public static final int PORT = 8888;
    private ServerSocket serverSocket;

    @Override
    public void run() {
        Game game = new Game(new Player("igrač1", 'X'), new Player("igrač2", 'O'));
        
        try{
            serverSocket = new ServerSocket(PORT);
            
            synchronized (this) {
                notifyAll();
            }

            while(true){
                Socket socket = serverSocket.accept();
                new Thread(new ClientHandler(socket, game)).start();
            }
            
        } catch(IOException e){
            e.printStackTrace();
        } finally {
            System.out.println("SERVER NIT JE ZAVRŠENA");
        }
    }
}
