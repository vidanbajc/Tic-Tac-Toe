package packageMain;

import client.Client;
import gui.Interface;
import java.io.IOException;
import javax.swing.SwingUtilities;
import server.Server;

public class Main {

    public static void main(String[] args) {
        Thread serverNit = new Thread(new Server());
        serverNit.setDaemon(true);
        serverNit.start();

        try {
            Thread.sleep(300);
        } catch (InterruptedException ex) {
            System.getLogger(Main.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        try {
            Client client = new Client("localhost", Server.PORT);
            new Interface(client).setVisible(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
