package Bucles;
import java.util.Scanner;
/**
pedir un número y calcular su factorial. por ejemplo el factorial de 5 se 
denota 5! y es igual a 5 x 4 x 3 x 2 x 1 = 120.
 */
public class Ejercicio_3_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un num: ");
        int num = sc.nextInt();
        int resultFactorial=1;
        for(int i=num; i!=0;i--){
            resultFactorial*=i;
        }

        System.out.println("El factorial de "+num+"! es: "+resultFactorial);
    }
}