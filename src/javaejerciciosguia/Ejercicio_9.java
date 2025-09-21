
package javaejerciciosguia;

import java.util.Scanner;


public class Ejercicio_9 {

  /*
    Realizar un programa que solo permita introducir solo frases o palabras de 8 de 
    largo. Si el usuario ingresa una frase o palabra de 8 de largo se deberá de imprimir 
    un mensaje por pantalla que diga “CORRECTO”, en caso contrario, se deberá 
    imprimir “INCORRECTO”. Nota: investigar la función Lenght() en Java.
  */
  
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    String frase;
    int longitud;
    System.out.println("Ingrese una palabra/frase : ");
    frase = entrada.nextLine();
    longitud = frase.length();
    
    if(longitud == 8){
      System.out.println("CORRECTO!");
    }else{
      System.out.println("INCORRECTO!");
    }
    
//    System.out.println("Ingrese una palabra/frase : ");
//    String frase = entrada.nextLine();
//    
//    if(frase.length() == 8){
//      System.out.println("CORRECTO!");
//    }else{
//      System.out.println("INCORRECTO!");
//    }
    
  }
  
}
