/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d;


/**
 *
 * @author JOEL REINOSO
 */

import java.util.Arrays;

public class Programa2_Ordenacion2D {

        // Metodo para ordenar una fila especifica
    public static void ordenarFila(int[][] mat1, int i) {
        if (i >= 0 && i < mat1.length) {
            Arrays.sort(mat1[i]);
        } else {
            
            System.out.println("No existe esta fila");
        }
    }

    // Impresion de la matriz
    public static void imprimir(int[][] a) {
        for (int[] f : a) {System.out.println(Arrays.toString(f));
        }
    }
    
    public static void main(String[] args) {
        // Declaracion de matriz
        int[][] mat1 = {
            {8, 5, 1},
            {3, 7, 4},
            {9, 2, 6}
        };
        //fila que se va a ordenar
        int filaordena =0; 

        System.out.println("Matriz original");
        imprimir(mat1);
        System.out.println();
        System.out.println("La fila que usted eligio para ordenar es la " +filaordena);

        // Ordenar la fila especificada
        ordenarFila(mat1, filaordena);
        
        System.out.println();
        System.out.println("Matriz con la fila " + filaordena + " ordenada");
        imprimir(mat1);
    }
}
