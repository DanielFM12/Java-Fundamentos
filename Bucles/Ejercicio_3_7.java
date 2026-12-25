package Bucles;
import java.util.Scanner;
/**
Diseñar un programa que muestre el producto de los 10 primeros números 
impares
 */
public class Ejercicio_3_7 {
    public static void main(String[] args) {
        // producto de un num impar con otro num impar -> productoImpares = 1 * 3 = 3 
        //  3 * 5 = 15 | 15 * 7 ... productoImpares *= numImpar
        int cont, num=0, productoImpares=0;
        for(cont=1; cont <= 10; cont++){
            if(num%2==1){
                productoImpares*=num;
                num++;
            } else {cont--;}
        }
        System.out.println("El producto de los 10 njmdros impares es: "+productoImpares);
        //System.out.println("7 % 2 == 1 "+(7%2)+" "+(7%2==1) );
    }
}