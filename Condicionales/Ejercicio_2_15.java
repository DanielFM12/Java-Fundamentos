package Condicionales;
import java.util.Scanner;
/**
idear un programa que solicite al usuario un número comprendido entre 1 y 7,
correspondiente a un dia de la semana. se debe mostrar el nombre del dia de
la semana al que corresponde. por ejemplo el número 1 corresponde a lunes
y el 6 a sábado.
 */
public class Ejercicio_2_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese num: ");
        int dia = sc.nextInt();

        switch (dia) {
            case 1:
                System.out.print("El num "+dia+" corresponde a: Lunes");
                break;
            case 2:
                System.out.print("El num "+dia+" corresponde a: Martes");
                break;
            case 3:
                System.out.print("El num "+dia+" corresponde a: Miércoles");
                break;
            case 4:
                System.out.print("El num "+dia+" corresponde a: Jueves");
                break;
            case 5:
                System.out.print("El num "+dia+" corresponde a: Viernes");
                break;
            case 6:
                System.out.print("El num "+dia+" corresponde a: Sabado");
                break;
            case 7:
                System.out.print("El num "+dia+" corresponde a: Domingo");
                break;
            default:
                break;
        }
    }
}