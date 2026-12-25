package Condicionales;
import java.util.Scanner;
/**
Pedir un número entre 0 y 9.999, y decir si es capicua
 */
public class Ejercicio_2_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un num: ");
        int num = sc.nextInt();

        boolean esCapicua=false;
        //System.out.println(num%100 + " " + num%10 + " " + num%1000);
        //System.out.println((num-num%100) + " " + (num-num%10) + " " + (num-num%1000));
        //System.out.println( ((num-num%10)/10) + " " + num%10 + " " + ((num-num%100)/100) + " " + ((num-num%1000)/1000) );

        //si el num es 0 o 1 sola cifra no es capicua
        if(num == 0 || num <= 9){
            esCapicua=false;
        }
        //si el num es > 2 cifras, preguntar si cumple la norma de capicua
        //2 cifras - 1er cifra y 2da deben ser iguales 
        if(num > 9 && num <= 99){
            //System.out.println( ((num-num%10)/10) + " " + num%10);

            if( ((num-num%10)/10) == num%10 ){
                esCapicua=true;
            } 
        }
        //3 cifras - 1er y 3er deben ser iguales 
        if(num > 99 && num <= 999){
            if( ((num-num%100)/100) == num%10 ){
                //System.out.println( ((num-num%100)/100) + " " + num%10);
                esCapicua=true;
            }
        }
        //4 cifras - 1er y 2do deben ser iguales que el 4to y 3ro
        if(num > 999 && num <= 9999){
            //System.out.println( ((num-num%1000)/1000) + " " + num%10 + " " + ((num%1000-num%100)/100) + " " + ((num%100-num%10)/10) );
            if( ((num-num%1000)/1000) == num%10 && ((num%1000-num%100)/100) == ((num%100-num%10)/10) ){
                esCapicua=true;
            }
        }

        if (!esCapicua){
            System.out.println("El número No es capicua");
        } else {
            System.out.println("El número Si es capicua");
        }
    }
}