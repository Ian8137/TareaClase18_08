/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio6_pag228;

/**
 *
 * @author ianmo
 */
import java.util.HashMap;
import java.util.Scanner;
public class Ejercicio6_pag228 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        HashMap<String, String> usuarios = new HashMap<>();
        usuarios.put("Julio","1234");
        usuarios.put("sofia","clave1");
        usuarios.put("juan","contrasena");
        usuarios.put("maria","100pre100");
        Scanner scanner = new Scanner(System.in);
        int intentos = 3;
        while (intentos>0){
            System.out.print("Usuario: ");
            String usuario = scanner.nextLine();
            System.out.print("Contrasena: ");
            String contraseña = scanner.nextLine();
            if (usuarios.containsKey(usuario) && usuarios.get(usuario).equals(contraseña)) {
                System.out.println("Ha accedido al area restringida");
                return;
            } else {
                intentos--;
                if (intentos>0) {
                    System.out.println("Datos incorrectos. Te quedan "+intentos+" intento(s).");
                }
            }
        }
        System.out.println("Lo siento, no tiene acceso al area restringida.");
    }
    
}
