package Bucles;
import java.util.Scanner;
/**
Escribir todos los múltiplos de 7 menores que 100
 */
public class Ejercicio_3_6 {
    public static void main(String[] args) {
        int limite=100; int result, i=0; 
        result = 7 * i;
        while(result<limite){
            System.out.println("7 × "+i+" = "+result);
            i++;
            result = 7 * i;
        }
    }
}