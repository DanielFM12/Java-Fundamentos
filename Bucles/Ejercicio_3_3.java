package Bucles;
import java.util.Scanner;
/**
Realizar el juego el número secreto, que consiste en acertar un número
desconocido (generado aleatoriamente entre 1 y 100). para ello se leen por
teclado una serie de números, para los que se indica: mayor o menor, según 
sea mayor o menor con respecto al número secreto. el proceso termina cuando
el usuario acierta o cuando se rinde (introduciendo un -1).
 */
public class Ejercicio_3_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int numSecreto = (int) (Math.random() * 100 +1);

        System.out.print("Ingrese un numero: ");
        int num = sc.nextInt();
        boolean acerto = false;
        while (num != -1 && acerto == false) {
            
            if(num == numSecreto){
                acerto = true;
                System.out.println("Acertaste el número secreto es: " + numSecreto);
            } else {
                if(num<numSecreto){
                    System.out.println("Menor");
                } else if(num>numSecreto){
                    System.out.println("Mayor");
                }
            }
            
            if(!acerto){
                System.out.print("Ingrese un num: ");
                num = sc.nextInt();
            }
        }
    }
}