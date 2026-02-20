package com.mycompany.vectores;
import java.util.Scanner;
public class declaracion_de_vectores4 {
    public static void main(String[] args) {
        
        //leer el teclado
        Scanner S = new Scanner(System.in);
        
        //declarar vector
        int x[] =new int[5];
        //declarar indice
        int i;
        
        //guardar una constantes al vector
        x[0]=1;
        x[1]=10;
        x[2]=8;
        x[3]=12;
        x[4]=15;    
        
        //prints
        for(i=0;i<5;i++){
            System.out.println("posicion "+i+" contiene "+x[i]);
        }
    }
    
}
