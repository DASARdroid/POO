import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Ventana extends JFrame {
    JButton boton;
    ArrayList<Double> puntos;

    public Ventana(ArrayList<Double> puntos){
        setTitle("Practica 04");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        boton = new JButton("Te juro que no tengo malware");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double distancia = Punto.distancia(puntos);
                JOptionPane.showMessageDialog(null, "Distancia: " + distancia);
            }
        });
        add(boton);
    }
}
