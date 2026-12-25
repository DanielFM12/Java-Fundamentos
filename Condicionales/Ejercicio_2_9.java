package Condicionales;
import java.util.Scanner;
/**
Escribir una aplicación que indique cuántas cifras tiene un número entero 
introducido por teclado, que estará comprendido entre 0 y 99.999
 */
public class Ejercicio_2_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un num: ");
        int num = sc.nextInt();

        int contCifras=0;
        if(num>0){
            contCifras++;
            if(num>9){
                contCifras++;
                if(num>99){
                    contCifras++;
                    if(num>999){
                        contCifras++;
                        if(num>9999){
                            contCifras++;
                        }
                    }
                }
            }
        }

        System.out.println("El num tiene : " + contCifras + " cifras");
    }
}