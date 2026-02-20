package com.mycompany.vectores;
import java.util.Scanner;
public class declaracion_de_vectores6 {
    public static void main(String[] args) {
        
        //leer el teclado
        Scanner S = new Scanner(System.in);
        
        //declarar vector
        int x[] = new int[5];
        
        //declarar indice
        int i;
        
        //se usa el lector del teclado
        for(i=0;i<5;i++){
            System.out.println("ingrese el valor de la posicion " + i);
            x[i]=S.nextInt();
        }
        
        //prints
        System.out.println();
        System.out.print("X[5]= ");
        for(i=0;i<5;i++){
            System.out.print("{"+x[i]+"}");
        }
    }
    
}
