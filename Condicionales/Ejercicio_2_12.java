package Condicionales;
import java.util.Scanner;
/**
Pedir el dia, mes y año de una fecha e indicar si la fecha es correcta. 
recordamos que existen meses con 28, 30 y 31 dias. No consideraremos los años
bisiestos.
 */
public class Ejercicio_2_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //pediria 1ro dia, 2do mes y 3ro año.
        System.out.print("Ingrese Dia: ");
        int dia = sc.nextInt();
        System.out.print("Ingrese Mes: ");
        int mes = sc.nextInt();
        System.out.print("Ingrese Anio: ");
        int anio = sc.nextInt();

        boolean fechaCorrecta;

        //preguntaria si son correctas. dia > 0 y (dia == 28 o (dia >= 30 y dia <= 31); 
        // mes > 0 y mes <= 12 ; anio > 0


        if(anio > 0) {
            fechaCorrecta=true;

            if (mes > 0 && mes <= 12){
                fechaCorrecta=true;
/* 
                if( dia > 0 && (dia == 28 || (dia >= 30 && dia <= 31)) ) {
                    fechaCorrecta = true;
        //luego veria si los num de dias coincide con el mes que corresponda

        // 28 dias - febrero 2 
        // 30 dias - abril 4, junio 6, septiembre 9 y noviembre 11
        // 31 dias - enero 1, marzo 3, mayo 5, julio 7, agosto 8, octubre 10 y diciembre 12
        
        // meses en orden num: enero, febrero, marzo, abril, mayo, junio, julio, agosto, 
        // septiembre, octubre, noviembre, diciembre 
                } else {
                    fechaCorrecta = false;
                }
 */
                switch (mes) {
                    case 1:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 2:
                        if(dia > 0 && dia <= 28) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 3:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 4:
                        if(dia > 0 && dia <= 30) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 5:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 6:
                        if(dia > 0 && dia <= 30) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 7:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 8:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 9:
                        if(dia > 0 && dia <= 30) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 10:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 11:
                        if(dia > 0 && dia <= 30) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                    case 12:
                        if(dia > 0 && dia <= 31) {fechaCorrecta=true;}
                        else {fechaCorrecta=false;}
                        break;
                }

            } else {
                fechaCorrecta=false;
            }

        } else {
            fechaCorrecta=false;
        }

        // mostraría si es correcta la fecha o incorrecta 
        if(fechaCorrecta){
            System.out.println("La Fecha es Correcta");
        } else {
            System.out.println("La Fecha es Incorrecta");
        }
    }
}