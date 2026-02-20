package com.mycompany.vectores;
import java.util.Scanner;
public class declaracion_de_vectores3 {
    public static void main(String[] args) {
        
        //leer el teclado
        Scanner S =  new Scanner(System.in);
        
        //declarar vectores
        int x[]={1,3,10,11};
        String names[]={" juan "," lucas "," maria "};
        
        //declarar indice
        int i;
        
        //prints
        for(i=0;4>i;i++){
            
            System.out.println("posicion "+i+" contiene "+x[i]);
            
        }
        for(i=0;3>i;i++){
            
            System.out.println("posicion "+i+" contiene"+names[i]);
            
        }
    }
    
}
