/* Pedir al usuario su edad y mostrar la que tendra el procimo año */
import java.util.Scanner;
import java.util.Locale;

public class Ejercicio_1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Por favor, ingresá tu edad: ");
        int edad = sc.nextInt(); // Lee un número entero
        edad++;
        System.out.println("El procimo año tendras: " + edad);

    }
}
