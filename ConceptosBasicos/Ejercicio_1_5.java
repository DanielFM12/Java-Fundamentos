/**
 * Ejercicio_1_5 Necesitamos una aplicacion que calcule la media aritmetica de dos notas enteras. Hay
 * que tener en cuenta que la media puede contener decimales.
 */
import java.util.Scanner;

public class Ejercicio_1_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Pido que ingrese las 2 notas enteras
        System.out.print("Ingrese la nota N°1: ");
        int nota1 = sc.nextInt();
        System.out.print("Ingrese la nota N°2: ");
        int nota2 = sc.nextInt();

        //Sumamos los valores y dividimos por cantidad de notas
        float media_aritmetica = ( (float)nota1 + (float)nota2)/2;

        //Resultado de la media con posibles decimales
        System.out.println("El valor de la Media aritmetica es: " + media_aritmetica);
    }
}