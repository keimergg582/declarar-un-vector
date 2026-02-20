package com.mycompany.vectores;
import java.util.Scanner;
public class declaracion_de_vectores5 {
    public static void main(String[] args) {
        
        //leer el teclado
        Scanner S = new Scanner(System.in);
        
        //declarar vector
        int x[] = new int[5];
        
        //declarar indice
        int i;
        
        //prints
        for(i=0;i<5;i++){
            System.out.println("ingrese el valor de la posicion " + i);
            x[i]=S.nextInt();
        }
        System.out.println();
        for(i=0;i<5;i++){
            System.out.println("posicion "+ i +" contiene "+ x[i]);
        }
    
    }
}