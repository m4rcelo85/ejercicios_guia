
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_5 {

  /*
  Escribir un programa que lea un número entero por teclado y muestre por pantalla 
  el doble, el triple y la raíz cuadrada de ese número. Nota: investigar la función 
  Math.sqrt().
  */
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in).useDelimiter("\n");
    
    int numero;
    int elDoble;
    int elTriple;
    double raizCuadrada;
    
    System.out.println("Ingrese un numero : ");
    numero = entrada.nextInt();
    
    elDoble = 2 * numero;
    
    elTriple = 3 * numero;
    
    raizCuadrada = Math.sqrt(numero);
    
    System.out.println("El doble del numero es : "+elDoble);
    System.out.println("El triple del numero es : "+elTriple);
    System.out.println("La raiz cuadrada del numero es : "+raizCuadrada);
    
//    System.out.println("Ingrese un numero : ");
//    int numero = entrada.nextInt();
//    
//    System.out.println("El doble del numero es : "+numero*2);
//    System.out.println("El triple del numero es : "+numero*3);
//    System.out.println("La raiz cuadrada del numero es : "+Math.sqrt(numero));
    
  }
  
}
