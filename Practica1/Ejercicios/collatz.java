
import java.util.Scanner;

public class collatz{
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        System.out.println("Introduce un entero positivo:");
        int n= e.nextInt();
        System.out.println("Conjetura de Collatz:");
        coll(n);
        e.close();
    }
    public static void coll(int n){
        if(n==1){
            System.out.println(" "+n);
            return;
        }else if(n%2==0){
            System.out.print(" "+n);
            coll(n/2);
        }else{
            System.out.print(" "+n);
            coll(3*n+1);
        }
    }
}
