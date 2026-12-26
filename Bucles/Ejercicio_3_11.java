package Bucles;
import java.util.Scanner;

import javax.sound.midi.Synthesizer;
/**
diseñar una aplicación que muestre las tablas de multiplicar del 1 al 10.
 */
public class Ejercicio_3_11 {
    public static void main(String[] args) {

        for(int i=1;i<=10;i++){
            System.out.println();
            System.out.println("Tabla de multiplicar del: "+i);
            for(int j=1;j<=10;j++){
                System.out.println(i+" × "+j+" = "+(i*j));
            }
        }
    }
}