/**
 * Ejercicio_1_4 El tipo short permite almacenar valores comprendidos entre -32 768 y 32 767. Se pide
 * escribir un programa que compruebe que el rango de valores de un tipo se comporta de forma ciclica,
 * es decir, el valor siguiente al macimo es el valor minimo y viceversa.
 */
import java.util.Scanner;

public class Ejercicio_1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        short macimo = 32767;
        System.out.print("El valor de la variable short tiene ahora: " + macimo + "/nLe sumo ahora + 1");
        macimo++;
        System.out.println("El valor de Short ahora es: " + macimo);
        
    }    
}