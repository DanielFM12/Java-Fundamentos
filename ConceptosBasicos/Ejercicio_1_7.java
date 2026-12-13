/**
 * Ejercicio_1_7 Seria interesante disponer de un programa que pida como entrada un numero decimal y
 * lo muestre redondeado al entero mas procimo.
 */
import java.util.Scanner;

public class Ejercicio_1_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Pido un num decimal
        System.out.print("Ingrese un numero decimal: ");
        double num = sc.nextFloat();

        //Redondeo al entero cercano, si es mayor a .5 +1 sino .0
        double resultado = num + 0.5 ;
        int num_redondeado = (int)resultado;

        //muestro el num redondeado al entero mas procimo.
        System.out.println("El num redondeado es: " + num_redondeado);
    }
}