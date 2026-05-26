/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estructuragrafos;

/**
 *
 * @author dairo
 */
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== GRAFO ===");
        System.out.println("  1 - Dirigido");
        System.out.println("  2 - No dirigido");
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();

        System.out.print("Numero de nodos: ");
        int n = sc.nextInt();

        Grafo grafo = (opcion == 1)
                ? new GrafoDirigido(n)
                : new GrafoNoDirigido(n);

        grafo.pedirNombres(sc);
        grafo.pedirConexiones(sc);
        grafo.imprimirMatriz();

        System.out.println("\nNodos disponibles:");
        for (int i = 0; i < n; i++)
            System.out.println("  " + i + " = " + grafo.nombres[i]);

        System.out.print("\nIndice del nodo ORIGEN: ");
        int origen = sc.nextInt();
        System.out.print("Indice del nodo DESTINO: ");
        int destino = sc.nextInt();

        System.out.println("\n=== Todos los caminos ===");
        grafo.buscarCaminos(origen, destino);
        grafo.imprimirResultados();

        sc.close();
    }
}
