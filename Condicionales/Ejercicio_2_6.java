package Condicionales;

import java.util.Scanner;

/**
Pedir dos números y mostrarlos ordenados de forma decreciente.
 */
public class Ejercicio_2_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // pido 2 nums 
        System.out.print("ingrese un num: ");
        int num1 = sc.nextInt();
        System.out.print("ingrese un num: ");
        int num2 = sc.nextInt();

        int n1=0, n2=0;
        if(num1 > num2) {
            n1= num1;
            n2= num2;
        } else if (num2 > num1) {
            n1= num2;
            n2= num1;
        }

        // los muestro ordenados en decreciente 
        System.out.print("números ordenados de forma decreciente: " + n1 + ", " + n2);
    }
}