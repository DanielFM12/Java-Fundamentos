package Bucles;
import java.util.Scanner;
/**
Se desea implementar una aplicación que pida al usuario que introduzca un 
número comprendido entre 1 y 10. debemos mostrar la tabla de multiplicar de
dicho número. el código tendrá que asegurarse de que el número introducido
se encuentra entre el 1 y el 10.
 */
public class Ejercicio_3_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean numDentroRango=false; int num=0;

        while (numDentroRango!=true) {

            System.out.print("Ingrese un num: ");
            num = sc.nextInt();

            if(num > 0 && num <= 10){
                numDentroRango=true;
            } else {
                System.out.println("Numero fuera de rango, debe ser entre 1 y 10");
            }
            
        }


        for(int i=1; i<=10; i++){
            System.out.println(num+" × "+i+" = "+(num*i));
        }
    }
}