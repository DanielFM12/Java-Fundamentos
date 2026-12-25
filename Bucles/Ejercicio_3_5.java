package Bucles;
import java.util.Scanner;
/**
desarrollar un programa que solicite los valores mínimos y máximos de un 
rango. a continuación solicitará por teclado un número que debe estar dentro 
del rango. Si el valor introducido no pertenece al rango, la aplicación 
volvera a pedir otro valor, y asi repetidas veces, hasta que el valor se 
encuetre dentro del rango.
 */
public class Ejercicio_3_5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Ingrese valor mínimo: ");
        int min = sc.nextInt();
        System.out.print("Ingrese valor máximo: ");
        int max = sc.nextInt();
        int num;
        for(int i=min; i<=max; i++){
            System.out.println("Ingrese un num dentro del rango: ");
            num = sc.nextInt();

            if(num > max || num < min){
                System.out.println("Este num no esta dentro del rango!");
                i--;
            } else if(num < max && num > min){
                i=max;
            }
        }
    }
}