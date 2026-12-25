package Condicionales;

import java.util.Scanner;

/**
Pedir tres números y mostrarlos ordenados de mayor a menor
 */
public class Ejercicio_2_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // pido 3 nums
        System.out.print("ingrese un num: ");
        int num1 = sc.nextInt();
        System.out.print("ingrese un num: ");
        int num2 = sc.nextInt();
        System.out.print("ingrese un num: ");
        int num3 = sc.nextInt();

        int menor=0, medio=0, mayor=0;

        if(num2 > num1 && num2 > num3){
            mayor=num2; 
            if(num3 < num1){
                menor=num3;
                medio=num1;
            } else if (num1 < num3){
                menor=num1;
                medio=num3;
                }
            }

        if(num3 > num1 && num3 > num2){
            mayor=num3;
            if(num1 < num2){
                menor=num1;
                medio=num2;
            } else if(num2 < num1){
                menor=num2;
                medio=num1;
            }
        }
        
        if(num1 > num2 && num1 > num3){
            mayor=num1;
            if(num2 < num3){
                menor=num2;
                medio=num3;
            } else if(num3 < num2){
                menor=num3;
                medio=num2;
                }
        } 

        // los ordeno de mayor a menor
        System.out.println("los numeros ordenados de mayor a menor serían asi: " + mayor + " " + medio + " " + menor);
    }
}