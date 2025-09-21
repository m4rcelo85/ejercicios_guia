
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_6 {
  /*
    Implementar un programa que dado dos números enteros determine cuál es el 
    mayor y lo muestre por pantalla
  */
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    int numero1, numero2;
    System.out.println("Ingrese el primer numero : ");
    numero1 =entrada.nextInt();
    System.out.println("Ingrese el segundo numero : ");
    numero2 =entrada.nextInt();
    
    if(numero1 > numero2){
      System.out.println("El numero mayor es : "+numero1);
    }else{
      System.out.println("El numero mayor es : "+numero2);
    }
    
  }
  
}
