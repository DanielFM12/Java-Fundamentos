package Bucles;
import java.util.Scanner;
/**
dadas 6 notas escribir la cantidad de alumnos aprobados condicionados (=4) y
suspensos.
 */
public class Ejercicio_3_13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int nota, cantAlumnAprob=0, cantSuspenso=0;

        for(int i=1;i<=6;i++){
            System.out.print("Ingrese Nota: ");
            nota=sc.nextInt();
            
            if(nota==4){
                cantAlumnAprob++;
            } else if(nota<4){
                cantSuspenso++;
            }
        }

        System.out.println("La cantidad de alumnos aprobados condicionado es: "+cantAlumnAprob);
        System.out.println("La cantidad de alumnos suspendidos es: "+cantSuspenso);
    }
}