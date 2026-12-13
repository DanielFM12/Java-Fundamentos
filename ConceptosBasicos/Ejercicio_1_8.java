/**
 * Ejercicio_1_8 Un frutero necesita calcular los beneficios anuales que obtiene de la venta de manzanas
 * y peras. por este motivo es necesario doseñar un aplicacion que solicite las ventas (en kilos) de 
 * cada trimestre para cada fruta. la aplicacion mostrara el immporte total sabiendo que el precio del
 * kilo de manzanas esta fijado en 2.35 euros y el kilo de peras esta fijado en 1.95 euros.
 */
import java.util.Scanner;

public class Ejercicio_1_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Planteamiento: Calcular anuales -> 12 Meses. Kilos -> 5.7kg o 10.28kg. Cada Trimestre -> 4 veces que pide 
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

        //Muestro el importe total multiplicando kilo manzana total * precioFijado.. lo mismo con Peras
        double importeTotalManzanas = venta_manzanasTotales*2.35 ;
        double importeTotalPeras = venta_perasTotales*1.95;
        double importeTotal = importeTotalManzanas + importeTotalPeras;
        System.out.println("El importe total de Manzanas es: " + importeTotalManzanas);
        System.out.println("El importe total de Peras es: " + importeTotalPeras);
        System.out.println("El importe total es: " + importeTotal);
    }
}