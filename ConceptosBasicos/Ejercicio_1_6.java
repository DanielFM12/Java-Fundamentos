/**
 * Ejercicio_1_6 Modificar el ejercicio anterior para que muestre la parte entera de la media de tres 
 * notas decimales.
 */
import java.util.Scanner;

public class Ejercicio_1_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Pido que ingrese las 3 notas decimales
        System.out.print("Ingrese la nota N°1: ");
        float nota1 = sc.nextFloat();
        System.out.print("Ingrese la nota N°2: ");
        float nota2 = sc.nextFloat();
        System.out.print("Ingrese la nota N°3: ");
        float nota3 = sc.nextFloat();

        //Sumamos los valores y dividimos por cantidad de notas.
        float media_aritmetica = ( nota1 + nota2 + nota3 ) / 3;

        //Resultado de la media con valor entera
        System.out.println("El valor de la Media aritmetica es: " + (int)media_aritmetica);
    }    
}