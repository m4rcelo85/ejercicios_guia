
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_4 {

  /*
  Dada una cantidad de grados centígrados se debe mostrar su equivalente en 
  grados Fahrenheit. La fórmula correspondiente es: F = 32 + (9 * C / 5). 
  */
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    double gradosCentigrados;
    double gradosFahrenheit;
    
    System.out.println("Ingrese la temperatura en grados centigrados : ");
    gradosCentigrados = entrada.nextDouble();
    
    gradosFahrenheit =  32 + (9 * gradosCentigrados/5);
    
    System.out.println("La temperatura en grados fahrenheit es : "+gradosFahrenheit);
    
  }
  
}
