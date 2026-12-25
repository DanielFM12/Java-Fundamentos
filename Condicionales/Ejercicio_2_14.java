package Condicionales;
import java.util.Scanner;
/**
crear una aplicación que solicite al usuario una fecha (dia, mes y año) y 
muestre la fecha correspondiente al dia siguiente.
 */
public class Ejercicio_2_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese dia: ");
        int dia = sc.nextInt();
        System.out.print("Ingrese mes: ");
        int mes = sc.nextInt();
        System.out.print("Ingrese anio: ");
        int anio = sc.nextInt();

        if(dia == 28){
            dia=1;
            if(mes<12){
                mes++;
            } else{
                mes=1;
                anio++;
            }
        } else if(dia==30){
            dia=1;
            if(mes<12){
                mes++;
            } else{
                mes=1;
                anio++;
            }
        } else if(dia==31){
            dia=1;
            if(mes<12){
                mes++;
            } else{
                mes=1;
                anio++;
            }
        }else {dia++;}

        System.out.println("La fecha + 1 dia es: "+dia+"-"+mes+"-"+anio);
    }
}