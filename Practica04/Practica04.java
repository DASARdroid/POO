

import java.util.ArrayList;

public class Practica04 {
    public static void main(String args[]){
        ArrayList<Double> puntos = new ArrayList<Double>();
        for(String e: args){
            double num = Double.parseDouble(e);
            puntos.add(num);
        }
         Ventana ventana = new Ventana(puntos);
         ventana.setVisible(true);

    }
}
