package Bucles;
import java.util.Scanner;
/**
Pedir por consola un número n y dibujar un triángulo rectángulo de n 
elementos de lado, utilizado para ello asteriscos (*). por ejemplo para n=4
* * * *
* * *
* *
*

 */
public class Ejercicio_3_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();

        for(int i=num;i!=0;i--){

            for(int j=i;j!=0;j--){ 
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}