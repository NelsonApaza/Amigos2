/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lista_de_amigos;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author nelson
 */
public class Lista_de_Amigos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        ArrayList<Amigos> amigos = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Registrar nuevo amigo ---");

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Apellido: ");
            String apellido = sc.nextLine();

            System.out.print("Apodo: ");
            String apodo = sc.nextLine();

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            System.out.print("Estado sentimental (soltero, casado, amante, etc.): ");
            String estado = sc.nextLine();

            Amigos nuevoAmigo = new Amigos(nombre, apellido, apodo, edad, estado);
            amigos.add(nuevoAmigo);

            System.out.print("¿Deseas registrar otro amigo? (si/no): ");
            String respuesta = sc.nextLine().toLowerCase();
            if (!respuesta.equals("si")) {
                break;
            }
        }

        System.out.println("\n--- Lista de todos los amigos ---");
        for (Amigos amigo : amigos) {
            System.out.println(amigo);
        }

        System.out.println("\n--- Lista de amigos solteros ---");
        for (Amigos amigo : amigos) {
            if (amigo.getEstadoSentimental().equalsIgnoreCase("soltero")) {
                System.out.println(amigo);
            }
        }

        sc.close();
    }
    
}
