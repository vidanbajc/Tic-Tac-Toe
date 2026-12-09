package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe extends JFrame{
    private final JLabel igrac1 = new JLabel("igrač 1");
    private final JLabel igrac2 = new JLabel("igrač 2");
    private int igrac1Bodovi;
    private int igrac2Bodovi;
    private JLabel rezultat = new JLabel("  " +igrac1Bodovi + " - " + igrac2Bodovi+ "  ");
    private JPanel panel;

    public TicTacToe() {
        igrac1Bodovi = 0;
        igrac2Bodovi = 0;
        
        setSize(450, 450);
        setTitle("Iks-Oks");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dodajSadrzaj();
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
        
        panelRezultata.add(igrac1);
        panelRezultata.add(rezultat);
        panelRezultata.add(igrac2);
    }
    
    private void dodajDugmice(JPanel panelDugmica) {
        panelDugmica.setLayout(new GridLayout(3, 3, 1, 1));

        for (int i = 0; i < 9; i++) {
            JButton dugme = new JButton("");
            
            dugme.setBackground(Color.LIGHT_GRAY);
            dugme.setForeground(Color.WHITE);
            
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

        igrac1.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
        igrac2.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
        rezultat.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
    }
}
