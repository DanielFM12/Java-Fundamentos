/**
 * Ejercicio_1_9 Los precios de la fruta no suelen ser constantes; varian segun el mercado. Se pide
 * modificar el ejercicio anterior para que los precios no esten fijados y sea la aplicacion quien los
 * pida al usuario.
 */
import java.util.Scanner;

public class Ejercicio_1_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double venta_manzanasTotales, venta_perasTotales;

        //Pido que ingrese el valor de las ventas en kilos
        System.out.println("1er Trimestre");
        System.out.print("Ingrese Ventas en Kilos de Manzanas: ");
        double manzanas = sc.nextDouble();
        venta_manzanasTotales = manzanas;
        System.out.print("Ingrese Ventas en Kilos de Peras: ");
        double peras = sc.nextDouble();
        venta_perasTotales = peras;

        System.out.println("2do Trimestre");
        System.out.print("Ingrese Ventas en Kilos de Manzanas: ");
        manzanas = sc.nextDouble();
        venta_manzanasTotales += manzanas;
        System.out.print("Ingrese Ventas en Kilos de Peras: ");
        peras = sc.nextDouble();
        venta_perasTotales += peras;
        
        System.out.println("3er Trimestre");
        System.out.print("Ingrese Ventas en Kilos de Manzanas: ");
        manzanas = sc.nextDouble();
        venta_manzanasTotales += manzanas;
        System.out.print("Ingrese Ventas en Kilos de Peras: ");
        peras = sc.nextDouble();
        venta_perasTotales += peras;

        System.out.println("4to Trimestre");
        System.out.print("Ingrese Ventas en Kilos de Manzanas: ");
        manzanas = sc.nextDouble();
        venta_manzanasTotales += manzanas;
        System.out.print("Ingrese Ventas en Kilos de Peras: ");
        peras = sc.nextDouble();
        venta_perasTotales += peras;

        //Muestro el importe total multiplicando kilo manzana total * precioMercado.. lo mismo con Peras
        System.out.print("Ingrese el Precio de Mercado de Manzanas: ");
        double precioManzana = sc.nextDouble();
        System.out.print("Ingrese el Precio de Mercado de Peras: ");
        double precioPera = sc.nextDouble();

        double importeTotalManzanas = venta_manzanasTotales*precioManzana ;
        double importeTotalPeras = venta_perasTotales*precioPera;
        double importeTotal = importeTotalManzanas + importeTotalPeras;
        System.out.println("El importe total de Manzanas es: " + importeTotalManzanas);
        System.out.println("El importe total de Peras es: " + importeTotalPeras);
        System.out.println("El importe total es: " + importeTotal);
    }
}