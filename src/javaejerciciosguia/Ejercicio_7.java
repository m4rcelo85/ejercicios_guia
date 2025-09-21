
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_7 {
  /*
    Crear un programa que dado un numero determine si es par o impar.
  */
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    
    System.out.println("Ingrese un numero ");
    int numero = entrada.nextInt();
     
    if(numero != 0){
      if(numero % 2 == 0){
        System.out.println("El numero es par ");
      }else{
        System.out.println("El numero es impar ");
      }
    }else{
      System.out.println("El numero es 0(cero) ");
    }
    
    
  }
  
}
