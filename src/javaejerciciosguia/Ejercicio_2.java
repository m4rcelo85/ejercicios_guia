
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_2 {

  /*
  Escribir un programa que pida tu nombre, lo guarde en una variable y lo muestre 
  por pantalla.
  */
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    
    String nombre;
    
    System.out.println("Ingresa tu nombre : ");
    nombre = entrada.next();
    System.out.println("Hola "+nombre);


//    System.out.println("Ingresa tu nombre : ");
//    String nombre = entrada.next();
//    System.out.println("Hola "+nombre);
    
  }
  
}
