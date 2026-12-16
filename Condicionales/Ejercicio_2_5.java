package Condicionales;

import java.util.Scanner;

/**
Implementar un programa que pida por teclado un número decimal e indique si
es un número "casi-cero", que son aquellos, positivos o negativos, que se 
acercan a 0 por menos de 1 unidad, aunque curiosamente el 0 no se considera
un numero casi-cero. Ejemplos de números casi-cero son el 0.3, el -0.99 o
el 0.123. y numeros que no se consideran casi-ceros son: el 12.3, el 0 o
el -1.
 */
public class Ejercicio_2_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //ingreso num decimal
        System.out.print("Ingrese num decimal: ");
        double num = sc.nextDouble();
        
        //calculo si entra en requisitos de casi-cero.
        boolean esCasiCero = true;
        //if (num < 0) {num *= -1;}
        if(num == 0 || num >= 1 || num <= -1){
            esCasiCero = false;
        }
        if(esCasiCero){
            System.out.print("El num es Casi-Cero");
        } else{
            System.out.print("El num No es Casi-Cero");
        }

        
        //muestro si es casi-cero o no
    }
}