/**
 * Ejercicio_1_10 Diseñar una aplicacion que calcule la longitud y el area de una circunferencia. para
 * ello el usuario debe introducir el radio (que puede contener decimles). Recordamos:
 * Longitud = 2*pi * radio
 * area = pi * radio^2
 */
import java.util.Scanner;
import java.lang.Math;

public class Ejercicio_1_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Pido el valor del radio.
        System.out.print("Introduce el Radio: ");
        double radio = sc.nextDouble();

        //Calculo la longitud y area con el radio.
        double longitud = (2 * Math.PI) * radio;
        double area = (Math.PI) * (radio*radio);

        //Muestro la longitud y el area
        System.out.print("La longitud es: " + longitud + " y el area es: " + area);
    }
}