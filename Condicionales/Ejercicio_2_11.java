package Condicionales;
import java.util.Scanner;
/**
Pedir una nota de 0 a 10 y mostrarla de la forma: insuficiente (de 0 a 4), 
suficente (5), bien (6), Notable (7 y 8) y sobresaliente (9 y 10).
 */
public class Ejercicio_2_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una nota: ");
        int nota = sc.nextInt();
        //boolean correcto=true;

        /*switch (correcto) {
            case nota >= 0 && nota <= 4:
                
                break;
        
            default:
                break;
        } */

        if(nota >= 0 && nota <= 4){
            System.out.println("Insuficiente");
        }
        if(nota == 5){
            System.out.println("Suficente");
        }
        if(nota == 6){
            System.out.println("Bien");
        }
        if(nota == 7 || nota == 8){
            System.out.println("Notable");
        }
        if(nota == 9 || nota == 10){
            System.out.println("Sobresaliente");
        }

    }
}