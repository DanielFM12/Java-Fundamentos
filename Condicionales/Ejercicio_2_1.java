package Condicionales;

import java.util.Scanner;

/**
Diseñar una aplicación que solicite al usuario un número e indique si es par
o impar.
 */
public class Ejercicio_2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //solicito numero
        System.out.print("Ingrese un numero: ");
        int num = sc.nextInt();

        //calculo e indico si es par o impar 
        if(num % 2 == 0){
        System.out.print("El número es: Par");
        } else {
        System.out.print("El número es: Impar");
        }


    }
}