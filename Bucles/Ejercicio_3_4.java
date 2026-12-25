package Bucles;
import java.util.Scanner;
/**
Escribir una aplicación para aprender a contar, que pedira un número n y 
mostrara todos los números del 1 a n.
 */
public class Ejercicio_3_4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Ingrese un num: ");
        int num = sc.nextInt();

        for(int i=0; i<num; i++){
            System.out.print(" " + (i+1));
        }
    }
}