package Tablas;
import java.util.Scanner;
/**
Una tabla bidimensional t puede representar un mapa con distintos 
lugares (numerados de 0 a n) e indicar si existe paso del lugar i al 
lugar j, mediante el elemento t[i][j] con un valor true. Diseñar una 
aplicación que pregunte el número de lugares del mapa, cree una matriz 
de tipo mapa, y cargue los pasos que existe entre lugares.

Veamos un ejemplo: lugar0 —> lugar2 —> lugar1 —> lugar3
                                         |
                                       lugar0
                                       
                     (0  false  false  true  false)
                     (1  true   false  false  true)
la matriz mapa sera: (2  false  true   false false)
                     (3  false  false  false false)
                     (     0      1      2     3  )

La aplicación debe solicitar dos lugares, mediante sus números 
asignados, e indicar si existe algun posible camino entre ellos.
 */
public class EjercicioPropuesto_5_3 {
    public static void main(String[] args) {
        
    }
}