package Bucles;
import java.util.Scanner;
/**
Realizar un programa que nos pida un número n, y nos diga cuántos números 
hay entre 1 y n que sean primos. un numero primo es aquel que solo es 
divisible por 1 y por el mismo. veamos un ejemplo para n=8:

                      {1 -> primo
                      {2 -> primo
                      {3 -> primo
comprobamos todos los {4 -> No primo
números del 1 al 8.   {5 -> primo
                      {6 -> No primo 
                      {7 -> primo
                      {8 -> No primo 

resultado un total de 5 numeros primos.

 */
public class Ejercicio_3_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un num: ");
        int num = sc.nextInt();

        //boolean esPrimo = false; 
        int cont;
        for(int j=1;j<=num;j++){
            cont=0;
            for(int i=1;i<=j;i++){
                //System.out.println(num+" ÷ "+i+" = "+(num/i)+" | "+num+" % "+i+" = "+(num%i) );
                if(j%i==0){
                    cont++;
                }
            }
            if(j==1){
                System.out.println(j+" -> Primo");
            } else if(cont==2){
                //esPrimo=true;
                System.out.println(j+" -> Primo");
            } else{
                System.out.println(j+"-> No Primo");
            }

        }
        //System.out.print("8/1 "+8/1+" 8%1 "+8%1+" 8/8 "+(8/8)+" 8%8 "+8%8+" 8/7 "+8/7+" 8%7 "+8%7);
        //System.out.print("7/1 "+7/1+" 7%1 "+7%1+" 7/7 "+(7/7)+" 7%7 "+7%7+" 7/6 "+7/6+" 7%6 "+7%6);
    }
}