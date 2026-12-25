package Bucles;
import java.util.Scanner;
/**
un centro de investigación de la flora urbana necesita una aplicación que 
muestre cual es el arbol mas alto. para ello se introducira por teclado la
altura (en centímetros) de cada arbol (terminando cuando se utilice -1 como
altura). los arboles se identifican mediante etiquetas con numeros unicos 
correlativos, comenzando en 0. se pide diseñar una aplicación que resuelva 
el problema planteado.
 */
public class Ejercicio_3_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int etiqueta=0,etiquetaArbolMasAlto=0; double altura, alturaArbolMasAlto=0;
        do {
            System.out.println("Etiqueta N°"+etiqueta);
            System.out.print("Ingrese la Altura del Arbol en centímetros: ");
            altura = sc.nextDouble();
            System.out.println();

            if(altura>alturaArbolMasAlto){
                etiquetaArbolMasAlto=etiqueta;
                alturaArbolMasAlto=altura;
            }
            
            etiqueta++;
        } while (altura != -1);

        System.out.println("El arbol mas alto, es el de etiqueta: "+etiquetaArbolMasAlto+" y altura: "+alturaArbolMasAlto);
    }
}