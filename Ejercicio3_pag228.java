/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3_pag228;

/**
 *
 * @author ianmo
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Ejercicio3_pag228 {
    
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce 10 numeros enteros:");
        for (int i= 0; i <10;i++){
            System.out.print("Numero "+(i+1)+ ": ");
            int numero = scanner.nextInt();
            numeros.add(numero);
        }
        Collections.sort(numeros);
        System.out.println("Numeros ordenados:");
        numeros.forEach(System.out::println);
      
        
        
        
    }
}
