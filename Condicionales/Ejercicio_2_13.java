package Condicionales;
import java.util.Scanner;
/**
Escribir un programa que pida una hora de la forma: hora, minutos y segundos
el programa debe mostrar la hora un segundo mas tarde. un ejemplo:
hora actual [10:41:59] -> hora actual +1 segundo [10:42:00]
 */
public class Ejercicio_2_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //pido hora, min, seg
        System.out.print("Ingrese hora: ");
        int hora = sc.nextInt();
        System.out.print("Ingrese minuto: ");
        int min = sc.nextInt();
        System.out.print("Ingrese segundo: ");
        int seg = sc.nextInt();
        //los seg son de 0 a 59; los min de 0 a 59; las horas de 0 a 23
        /*boolean tieneCero=false; */ int cero=0, i=0;
        if(hora >= 0 && hora <= 9){
            //tieneCero=true;
            cero=0;
            i=1;
        }
        if(min >= 0 && min <= 9){
            //tieneCero=true;
            cero=0;
            if(i==1){
                i=12;
            } else {
                i=2;
            }
        }
        if(seg >= 0 && seg <= 9){
            //tieneCero=true;
            cero=0;
            if(i==12){
                i=123;
            }else if(i==1){
                i=13;
            }else if(i==2){
                i=23;
            }else{
                i=3;
            }
        }

        //si segundos es 59 al mostrarlo sera 00 y minutos sumara +1
        if(seg == 59){
            seg=0;
            //i=3
            if(i==12){
                i=123;
            }else if(i==1){
                i=13;
            }else if(i==2){
                i=23;
            }else{
                i=3;
            }
            if(min==59){
                min=0;
                //i=23;
                if(i==3){
                    i=23;
                } else if(i==13){
                    i=123;
                }
                if(hora==23){
                    hora=0;
                    //i=123;
                    if(i==23){
                        i=123;
                    }
                } else {
                    hora++;
                    if(hora>9){
                        if(i==123){
                            i=23;
                        }
                    }
                }
            } else {
                min++;
                if(min>9){
                    switch (i) {
                        case 23:
                            i=3;
                            break;
                        case 123:
                            i=13;
                            break;
                        default:
                            break;
                    }
                }
            }
        } else{
            seg++;
            if(seg>9)
                switch (i) {
                    case 3:
                        i=0;
                        break;
                    case 23:
                        i=2;
                        break;
                    case 13:
                        i=1;
                        break;
                    case 123:
                        i=12;
                        break;
                    default:
                        break;
                }
        }
        //si seg y minuto es 59, al mostrarlo sera 00:00 y hora suma +1
        //si seg, min es 59 y hora es 23, al mostrarlo sera 00:00:00 
        //si en segudo tiene num entre 0 y 58, se mostrará hora:min:seg+1

        //muestro hora con +1 seg 
        //si los nums de h, m o s. son >= 0 y <= 9. al mostrarlo debe tener una variable al 
        // lado que sea valor 0. por ej (cero + hora +":"+ cero + minuto +":"+ cero + seg)
        //sino mostrarlo tal cual por ej (hora +":"+ minuto +":"+ segundo)
        if(i>0){
            switch (i) {
                case 123:
                    System.out.println("[" + cero + hora +":"+ cero + min +":"+ cero + seg + "]");
                    break;
                case 1:
                    System.out.println("[" + cero + hora +":"+ min +":"+ seg + "]");
                    break;
                case 2:
                    System.out.println("[" + hora +":"+ cero + min +":"+ seg + "]");
                    break;
                case 3:
                    System.out.println("[" + hora +":"+ min +":"+ cero + seg + "]");
                    break;
                case 12:
                    System.out.println("[" + cero + hora +":"+ cero + min +":"+ seg + "]");
                    break;
                case 13:
                    System.out.println("[" + cero + hora +":"+ min +":"+ cero + seg + "]");
                    break;
                case 23:
                    System.out.println("[" + hora +":"+ cero + min +":"+ cero + seg + "]");
                    break;
                default:
                    break;
            }
        } else {
            System.out.println("["+hora+":"+min+":"+seg+"]");
        }
    }
}