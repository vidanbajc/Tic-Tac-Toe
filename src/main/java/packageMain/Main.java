package packageMain;

import client.Client;
import gui.Interface;
import java.io.IOException;
import javax.swing.SwingUtilities;
import server.Server;

public class Main {

    public static void main(String[] args) {
        Server server = new Server();
        Thread serverNit = new Thread(server);
        serverNit.setDaemon(true);
        serverNit.start();

        synchronized (server) {
            try {
                server.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        try {
            Client client = new Client("localhost", Server.PORT);
            new Interface(client).setVisible(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
