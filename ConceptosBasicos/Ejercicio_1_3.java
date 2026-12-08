/**
 * Ejercicio_1_3 Escribir una aplicacion que pida el año actual y el de nacimiento del usuario. Debe 
 * calcular su edad, suponiendo que en el año en curso el usuario ya ha cumplido años.
 */
import java.util.Scanner;

public class Ejercicio_1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int edad;
        System.out.print("Ingrese el año actual: ");
        int anio = sc.nextInt();
        System.out.print("Ingrese el año de nacimiento: ");
        int nacimiento = sc.nextInt();

        edad = anio-nacimiento;
        System.out.println("Su edad es: " + edad);
    }
}