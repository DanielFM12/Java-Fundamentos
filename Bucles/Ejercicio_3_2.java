package Bucles;

import java.util.Scanner;

/**
Un centro educativo nos ha pedido que diseñemos una aplicación para calcular 
algunos datos estadísticos de las edades de los alumnos. se introduciran 
datos hasta que uno de ellas sea negativo. la aplicación mostrará la suma de
todas las edades, la media, de cuántos alumnos hemos introducido las edades
y cuantos alumnos son mayores de edad. implementar la aplicación requerida.
 */
public class Ejercicio_3_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Ingrese edad: ");
        int edad = sc.nextInt();
        int sumaEdad=0, cont=0, contMayorEdad=0;
        double media=0.0;
        while (edad > 0) {
            
            sumaEdad += edad;
            cont ++;
            if(edad >= 18){
                contMayorEdad++;
            }

            System.out.print("Ingrese edad: ");
            edad = sc.nextInt();
        }
        media= sumaEdad/cont;

        System.out.println("La suma de las Edades es: " + sumaEdad);
        System.out.println("La media es: " + media);
        System.out.println("La cantidad de alumnos mayores de edad es: " + contMayorEdad);
    }
}