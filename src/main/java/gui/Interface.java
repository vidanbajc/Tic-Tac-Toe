package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import logic.GameLogic;

public class Interface extends JFrame{
    private final JLabel igrac1Labela = new JLabel("igrač 1");
    private final JLabel igrac2Labela = new JLabel("igrač 2");
    private JLabel rezultat = new JLabel("  " + 0 + " - " + 0 + "  ");
    private JPanel panel;
    private GameLogic gameLogic;

    public Interface(GameLogic gameLogic) {
        setSize(450, 450);
        setTitle("Iks-Oks");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dodajSadrzaj();
        this.gameLogic = gameLogic;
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
        panelRezultata.add(rezultat);
        panelRezultata.add(igrac2Labela);
    }
    
    private void dodajDugmice(JPanel panelDugmica) {
        panelDugmica.setLayout(new GridLayout(3, 3, 1, 1));

        for (int i = 0; i < 9; i++) {
            JButton dugme = new JButton("");
            
            int x = i / 3;
            int y = i % 3;
            
            dugme.setBackground(Color.LIGHT_GRAY);
            dugme.setForeground(Color.WHITE);
            
            ActionListener listener = new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent ev){
                    String rezultat = gameLogic.odigrajPotez(x, y);

                    if (rezultat == null) {
                        return;
                    }

                    dugme.setText(rezultat);
                    System.out.println(x + "," +  y);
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
        rezultat.setFont(new Font("Arial", Font.BOLD, velicinaFonta));
    }
}
