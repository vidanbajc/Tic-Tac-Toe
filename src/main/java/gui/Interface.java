package gui;

import client.Client;
import enums.Protocol;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Interface extends JFrame{
    private final JLabel igrac1Labela = new JLabel("igrač 1");
    private final JLabel igrac2Labela = new JLabel("igrač 2");
    private JButton[][] dugmici = new JButton[3][3];
    private JLabel bodovi = new JLabel("  " + 0 + " - " + 0 + "  ");
    private JPanel panel;
    private Client client;

    public Interface(Client client) {
        setSize(450, 450);
        setTitle("Iks-Oks");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                client.zatvori();
            }
        });
        dodajSadrzaj();
        this.client = client;
    }
    
    private void dodajSadrzaj(){
        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        
        JPanel panelRezultata = new JPanel();
        JPanel panelDugmica = new JPanel();
        JPanel panelTableDugmica = new JPanel(new GridBagLayout());
        
        dodajRezultat(panelRezultata);
        dodajDugmice(panelDugmica);
        
        panelTableDugmica.add(panelDugmica);
        
        panel.add(panelRezultata, BorderLayout.NORTH);
        panel.add(panelTableDugmica, BorderLayout.CENTER);
        add(panel);
        
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e){
                skalirajDugmice(panelDugmica);
                skalirajRezultat();
            }
        });
    }
    
    private void dodajRezultat(JPanel panelRezultata){
        panelRezultata.setLayout(new FlowLayout());
        
        panelRezultata.add(igrac1Labela);
        panelRezultata.add(bodovi);
        panelRezultata.add(igrac2Labela);
    }
    
    private void dodajDugmice(JPanel panelDugmica) {
        panelDugmica.setLayout(new GridLayout(3, 3, 1, 1));

        for (int i = 0; i < 9; i++) {
            JButton dugme = new JButton("");
            
            int x = i / 3;
            int y = i % 3;
            
            dugmici[x][y] = dugme;
            
            dugme.setFont(new Font("Arial", Font.BOLD, 20));
            dugme.setBackground(Color.LIGHT_GRAY);
            dugme.setForeground(Color.WHITE);
            
            ActionListener listener = new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent ev){
                    Protocol rezultat = client.odigrajPotez(x, y);

                    if (rezultat == Protocol.INVALID) {
                        JOptionPane.showMessageDialog(rootPane, "Izaberete slobodno polje!", "Upozorenje", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    
                    String poslednjiSimbol = String.valueOf(client.getGameState().getPoslednjiSimbol());

                    dugme.setText(poslednjiSimbol);
                    System.out.println(x + "," +  y);
                    
                    if (rezultat == Protocol.WIN) {
                        String poslednjiIme = client.getGameState().getPoslednjiIme();
                        int bodoviIgrac1 = client.getGameState().getBodoviIgrac1();
                        int bodoviIgrac2 = client.getGameState().getBodoviIgrac2();
                        
                        JOptionPane.showMessageDialog(rootPane, "Pobedio je " + poslednjiIme + "(" + poslednjiSimbol + ")");
                        bodovi.setText("  " + bodoviIgrac1 + " - " + bodoviIgrac2 + "  ");
                        restartujTablu();
                        return;
                    } 
                    if (rezultat == Protocol.DRAW) {
                        JOptionPane.showMessageDialog(rootPane, "Nerešeno!");
                        restartujTablu();
                    }
                }
            };
            
            dugme.addActionListener(listener);
            
            panelDugmica.add(dugme);
        }
    }
    
    private void skalirajDugmice(JPanel panelDugmica){
        int velicinaProzora = Math.min(this.getWidth(), this.getHeight());
        
        panelDugmica.setPreferredSize(
            new Dimension(
                (int)(velicinaProzora * 0.7),
                (int)(velicinaProzora * 0.7))
            );

        panelDugmica.revalidate();
    }
    
    private void skalirajRezultat(){
        int velicinaFonta = (int)(getWidth() * 0.034);

        igrac1Labela.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
        igrac2Labela.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
        bodovi.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
    }
    
    private void restartujTablu() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                dugmici[i][j].setText("");
                dugmici[i][j].setEnabled(true);
            }
        }
    }
}
