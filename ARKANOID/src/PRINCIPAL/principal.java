package PRINCIPAL;

import javax.swing.JFrame;
import CLASES.Juego;

public class principal {

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Arkanoid");
        Juego juego = new Juego();

        ventana.add(juego);
        ventana.setSize(800, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        
        ventana.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                juego.requestFocusInWindow();
            }
        });
        
        ventana.setVisible(true);
        juego.iniciarPartida();
        juego.requestFocusInWindow();
    }
}