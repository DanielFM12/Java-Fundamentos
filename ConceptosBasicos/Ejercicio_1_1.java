import java.util.Scanner; // 1. Importamos la herramienta para leer el teclado

public class Ejercicio_1_1{
    public static void main(String[] args) {
        // 2. Creamos el objeto Scanner conectado a la entrada estándar (teclado)
        Scanner sc = new Scanner(System.in);

        // 3. Pedimos el dato al usuario
        System.out.print("Por favor, ingresá un número: ");
        int numero = sc.nextInt(); // Lee un número entero

        // 4. Mostramos el resultado
        System.out.println("El número ingresado es: " + numero);

        // 5. Cerramos el Scanner (buena práctica)
        sc.close();
    }
}
