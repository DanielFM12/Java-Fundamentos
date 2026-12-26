package Bucles;
import java.util.Scanner;
/**
pedir 5 calificaciones de alumnos y decir al final si hay algún suspenso
 */
public class Ejercicio_3_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean haySuspenso = false; int cantSuspenso=0;

        for(int i=1;i<=5;i++){
            System.out.print("Ingrese una nota: ");
            int nota = sc.nextInt();

            if(nota < 5){
                haySuspenso = true;
                cantSuspenso++;
            }
        }

        if(haySuspenso){
            System.out.println("Si hay suspenso, un total de: "+cantSuspenso);
        } else{
            System.out.println("No hay suspenso");
        }
    }
}