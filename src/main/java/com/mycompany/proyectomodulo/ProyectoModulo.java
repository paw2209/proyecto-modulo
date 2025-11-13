

package com.mycompany.proyectomodulo;

import java.util.Scanner;

public class ProyectoModulo {

    public static void main(String[] args) {
        
        double nota;
        
        System.out.println("ingrese la nota del curso");
        
        Scanner capturanota = new Scanner (System.in);
        
        nota = capturanota.nextDouble(); 
       
        if (nota == 5) {
            
          System.out.println("felicidades, tu nota es perfecta: " + nota);
        }
            
        if (nota < 5 && nota >= 4) {
                
          System.out.println("tu resultado es bueno, pero puedes mejorar: " + nota);
        }
                
        if (nota >= 3 && nota < 4) {
           
            
           System.out.println("has pasado con un resultado mediocre: " + nota);
        }
        
        if (nota > 5) {
                System.out.println("esta nota no es valida");
                
        
        }
        else {
            if (nota < 3){
            
        System.out.println("has reprobado, que decepcion: " + nota);
                    
                }
        }    
                
        
        int opcion;
        System.out.println("Elegir estado ");
        
        System.out.println("Estado civil 1: casado 2:divorciado 3: viudo 4: soltero 5: otro");
        
        Scanner capturaestado = new Scanner(System.in);
        opcion = capturaestado.nextInt();
        
        String estadocivil = " ";
        
        switch(opcion)
        {
            case 0:
                estadocivil = "valor no especificado";
            break;    
            case 1:
                estadocivil = "casado";
            break;
            case 2:
                estadocivil = "divorciado";
            break;
            case 3:
                estadocivil = "viudo";
            break;
            case 4:
                estadocivil = "soltero";
            break;
            case 5:
                estadocivil = "otro";
            break;
            default:
            
                estadocivil = " eliga una opcion que este entre 1, 2, 3, 4, 5";
                
        }        
                
                System.out.println("el estado civil de pepito perez es: " + estadocivil );
                
                
    
                

    int i = 0;
    while (i<=100)
        
    {
        System.out.println(i);
        i++;
      
        
    }
        System.out.println("fin de la instruccion");
        
        
    }
}
