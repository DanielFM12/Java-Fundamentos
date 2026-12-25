package Bucles;

import java.util.Scanner;

/**
Diseñar un programa que muestre para cada número introducido por teclado si
es par, si es positivo y su cuadrado. el proceso se repetira hasta que el
número introducido por tecado sea 0.
 */
public class Ejercicio_3_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("ingrese un num: ");
        int num = sc.nextInt();
        int cuadrado=0;
        while (num != 0) {

            if(num % 2 == 0){
                System.out.println("El número " + num + " Es Par");
            } else {
                System.out.println("El número " + num + " Es Impar");
            }
            
            if(num > 0) {
                System.out.println("El numero es Positivo");
            } else{
                System.out.println("El numero es Negativo");
            }

            cuadrado=num*num;
            System.out.println("El Cuadrado es: " + cuadrado);

            System.out.print("ingrese un num: ");
            num = sc.nextInt();
        }
    }
}