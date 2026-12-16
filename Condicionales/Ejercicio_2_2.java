package Condicionales;

import java.util.Scanner;

/**
Pedir dos números enteros y decir si son iguales o no.
 */
public class Ejercicio_2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //pido 2 num enteros
        System.out.print("Ingrese valor de num 1: ");
        int num1 = sc.nextInt();
        System.out.print("Ingrese valor de num 2: ");
        int num2 = sc.nextInt();

        //calculo e indico si son iguales o no
         if(num1 == num2){
            System.out.print("los números son iguales");
         } else {
            System.out.print("los números no son iguales");
         }

    }
}