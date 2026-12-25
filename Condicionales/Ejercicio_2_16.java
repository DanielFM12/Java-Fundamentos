package Condicionales;
import java.util.Scanner;
/**
solicitar un número comprendido entre 1 y 99. el programa debe mostrarlo 
escrito. por ejmplo para 56 mostrar: cincuenta y seis
 */
public class Ejercicio_2_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese num: ");
        int num = sc.nextInt();

        int unidad=num%10; int decena=num-unidad;

        if(num<10){
            switch (unidad) {
                case 1:
                    System.out.println("Uno");
                    break;
                case 2:
                    System.out.println("Dos");
                    break;
                case 3:
                    System.out.println("Tres");
                    break;
                case 4:
                    System.out.println("Cuatro");
                    break;
                case 5:
                    System.out.println("Cinco");
                    break;
                case 6:
                    System.out.println("Seis");
                    break;
                case 7:
                    System.out.println("Siete");
                    break;
                case 8:
                    System.out.println("Ocho");
                    break;
                case 9:
                    System.out.println("Nueve");
                    break;
                default:
                    break;
            }
        } else if(num%decena==0){
            switch (decena) {
                case 10:
                    System.out.println("Diez");
                    break;
                case 20:
                    System.out.println("Veinte");
                    break;
                case 30:
                    System.out.println("Treinta");
                    break;
                case 40:
                    System.out.println("Cuarenta");
                    break;
                case 50:
                    System.out.println("Cincuenta");
                    break;
                case 60:
                    System.out.println("Sesenta");
                    break;
                case 70:
                    System.out.println("Setenta");
                    break;
                case 80:
                    System.out.println("Ochenta");
                    break;
                case 90:
                    System.out.println("Noventa");
                    break;
                default:
                    break;
            }
        } else{
            switch (decena) {
                case 10:
                    System.out.println("Diez");                    
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 20:
                    System.out.println("Veinte");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 30:
                    System.out.println("Treinta");
                        switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 40:
                    System.out.println("Cuarenta");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 50:
                    System.out.println("Cincuenta");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 60:
                    System.out.println("Sesenta");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 70:
                    System.out.println("Setenta");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 80:
                    System.out.println("Ochenta");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
                case 90:
                    System.out.println("Noventa");
                    switch (unidad) {
                        case 1:
                            System.out.println("Uno");
                            break;
                        case 2:
                            System.out.println("Dos");
                            break;
                        case 3:
                            System.out.println("Tres");
                            break;
                        case 4:
                            System.out.println("Cuatro");
                            break;
                        case 5:
                            System.out.println("Cinco");
                            break;
                        case 6:
                            System.out.println("Seis");
                            break;
                        case 7:
                            System.out.println("Siete");
                            break;
                        case 8:
                            System.out.println("Ocho");
                            break;
                        case 9:
                            System.out.println("Nueve");
                            break;
                    }
                    break;
            }
        }

        //System.out.println("Cincuenta"+" y "+"Seis");
        //System.out.println( decena+unidad +" "+num/decena+" "+num%decena+" "+(num%decena==0) );
    }
}