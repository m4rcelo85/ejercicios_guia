package javaejerciciosguia;

import java.util.Scanner;

public class Ejercicio_1 {

  /*
  Escribir un programa que pida dos números enteros por teclado y calcule la suma 
  de los dos. El programa deberá después mostrar el resultado de la suma 
   */
  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int numero1;
    int numero2;
    int resultado;
     
      System.out.println("Ingrese el primer numero");
      numero1 = entrada.nextInt();
      
      System.out.println("Ingrese el segundos numero");
      numero2 = entrada.nextInt();
    
      resultado = numero1 + numero2;

    System.out.println("La suma de los numeros es : "+resultado);
    
    
//      System.out.println("Ingrese el primer numero");
//      numero1 = entrada.nextInt();
//      
//      System.out.println("Ingrese el segundos numero");
//      numero2 = entrada.nextInt();
//    
//      System.out.println("La suma de los numeros es : "+(numero1 +numero2));
    
    
  }

}
