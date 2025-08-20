/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4_pag228;

/**
 *
 * @author ianmo
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Ejercicio4_pag228 {
     public static void main(String[] args) {
        ArrayList<String> palabras = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce 10 palabras:");
        for (int i =0;i <10;i++){
            System.out.print("Palabra "+(i+1)+": ");
            String palabra = scanner.nextLine();
            palabras.add(palabra);
        }
        Collections.sort(palabras);
        System.out.println("Palabras ordenadas alfabéticamente:");
        palabras.forEach(System.out::println);
    }
     
}
