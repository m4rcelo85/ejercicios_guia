
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_8 {
  /*
    Crear un programa que pida una frase y si esa frase es igual a “eureka” el programa 
    pondrá un mensaje de Correcto, sino mostrará un mensaje de Incorrecto. Nota: 
    investigar la función equals() en Java. 
  */
  
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    
    System.out.println("Ingrese una frase ");
    String frase = entrada.nextLine();
    
    if(frase.equals("eureka") || frase.equals("EUREKA")){
      System.out.println("Correcto!!");
    }else{
      System.out.println("Incorrecto!!");
    }
    
//    System.out.println("Ingrese una frase ");
//    String frase = entrada.nextLine();
//    
//    if(frase.equalsIgnoreCase("eureka")){
//      System.out.println("Correcto!!");
//    }else{
//      System.out.println("Incorrecto!!");
//    }
    
    
    
    
  } 
}
