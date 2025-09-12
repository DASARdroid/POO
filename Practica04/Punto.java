import java.util.ArrayList;


public class Punto {
    int x = 0, y = 0;

    public Punto() {}

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static double distancia(ArrayList<Double> puntos){
        double x1 = puntos.get(0);
        double y1 = puntos.get(1);
        double x2 = puntos.get(2);
        double y2 = puntos.get(3);
        double distancia = Math.hypot(x2 - x1, y2 - y1);
        return distancia;
    }

    public String toString() {
        return "Punto (x = " + x + " , y = " + y + ")";
    }
}