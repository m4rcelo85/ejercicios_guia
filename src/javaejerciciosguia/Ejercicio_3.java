
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_3 {
  
  /*
    Escribir un programa que pida una frase y la muestre toda en mayúsculas y 
    después toda en minúsculas. Nota: investigar la función toUpperCase() y 
    toLowerCase().
  */
  
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    
    String frase;
    String fraseMayusculas;
    String fraseMinusculas;
    System.out.println("Ingrese una frase ");
    frase = entrada.nextLine();
    
    fraseMayusculas = frase.toUpperCase();
    
    System.out.println("La frase en mayusculas : "+fraseMayusculas);
    
    fraseMinusculas = frase.toLowerCase();
    
    System.out.println("La frase en mayusculas : "+fraseMinusculas);
    
//    System.out.println("Ingrese una frase");
//    String frase = entrada.nextLine();
//    System.out.println("La frase en mayusculas : "+frase.toUpperCase());
//    System.out.println("La frase en mayusculas : "+frase.toLowerCase());
  }
}
