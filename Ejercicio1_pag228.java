/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1_pag228;

/**
 *
 * @author ianmo
 */
import java.util.ArrayList;
import java.util.Random;

public class Ejercicio1_pag228 {

    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        Random rand = new Random();
        int tamaño = rand.nextInt(11) + 10;
        for (int i =0; i <tamaño; i++) {
            numeros.add(rand.nextInt(101));
        }
        System.out.println("Lista generada:");
        numeros.forEach(System.out::println);
        System.out.println("Lista completa: " + numeros);
        int suma = 0;
        int minimo = numeros.get(0);
        int maximo = numeros.get(0);

        for (int num : numeros) {
            suma += num;

            if (num <minimo) {
                minimo = num;
            }

            if (num >maximo) {
                maximo = num;
            }
        }

        double media = (double) suma/numeros.size();
        System.out.println("Tamano de lista: " + tamaño);
        System.out.println("Suma: " + suma);
        System.out.printf("Media: %.2f\n", media);
        System.out.println("Maximo: " + maximo);
        System.out.println("Minimo: " + minimo);
        
        
    }
}
