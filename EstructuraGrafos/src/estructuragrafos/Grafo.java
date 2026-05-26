/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuragrafos;

/**
 *
 * @author dairo
 */
import java.util.Scanner;

public abstract class Grafo {

    protected int       n;
    protected int[][]   adj;
    protected int[][]   pesos;
    protected String[]  nombres;

    private int[]     camino;
    private boolean[] visitado;
    private int       longCamino;
    private int       totalCaminos;

    private int[]     caminoCorto;
    private int       longCorto;
    private int       pesoCorto;

    public Grafo(int n) {
        this.n      = n;
        adj         = new int[n][n];
        pesos       = new int[n][n];
        nombres     = new String[n];
        camino      = new int[n];
        caminoCorto = new int[n];
        visitado    = new boolean[n];
        pesoCorto   = Integer.MAX_VALUE;
    }

    // Cada subclase implementa cómo registra la arista
    protected abstract void agregarArista(int i, int j, int peso);

    // Pide nombres por consola
    public void pedirNombres(Scanner sc) {
        System.out.println("\n--- Nombre de cada nodo ---");
        for (int i = 0; i < n; i++) {
            System.out.print("  Nombre del nodo " + i + ": ");
            nombres[i] = sc.next();
        }
    }

    // Pide conexiones por consola
    public void pedirConexiones(Scanner sc) {
        System.out.println("\n--- Ingrese las conexiones ---");
        System.out.println("(Ingrese -1 para terminar las conexiones de un nodo)");

        for (int i = 0; i < n; i++) {
            System.out.println("\nNodo origen: " + nombres[i]);
            for (;;) {
                mostrarNodos();
                System.out.print("  Nodo destino (-1 para terminar): ");
                int dest = sc.nextInt();
                if (dest == -1) break;

                if (dest == i) {
                    System.out.println("  !! Un nodo no puede conectarse consigo mismo.");
                    continue;
                }
                if (dest < 0 || dest >= n) {
                    System.out.println("  !! Indice invalido.");
                    continue;
                }
                if (adj[i][dest] == 1) {
                    System.out.println("  !! Ya existe esa conexion.");
                    continue;
                }

                System.out.print("  Peso: ");
                int peso = sc.nextInt();
                agregarArista(i, dest, peso);
                System.out.println("  Conexion agregada.");
            }
        }
    }

    // Imprime la matriz de adyacencia
    public void imprimirMatriz() {
        System.out.println("\n=== Matriz de adyacencia ===");
        System.out.print("         ");
        for (int j = 0; j < n; j++) System.out.printf("%-10s", nombres[j]);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%-9s", nombres[i]);
            for (int j = 0; j < n; j++)
                System.out.printf("%-10s", adj[i][j] == 1 ? pesos[i][j] : 0);
            System.out.println();
        }
    }

    // DFS para ambos tipos de grafo
    public void buscarCaminos(int origen, int destino) {
        int[] pilaNode = new int[n];
        int[] pilaVec  = new int[n];
        int   tope     = 0;

        pilaNode[0]      = origen;
        pilaVec[0]       = 0;
        camino[0]        = origen;
        longCamino       = 1;
        visitado[origen] = true;

        for (;;) {
            int     actual    = pilaNode[tope];
            int     vecInicio = pilaVec[tope];
            boolean avanzamos = false;

            for (int v = vecInicio; v < n; v++) {
                if (adj[actual][v] == 1 && !visitado[v]) {
                    pilaVec[tope] = v + 1;
                    tope++;
                    pilaNode[tope] = v;
                    pilaVec[tope]  = 0;
                    camino[longCamino++] = v;
                    visitado[v] = true;

                    if (v == destino) {
                        registrarCamino();
                        visitado[v] = false;
                        longCamino--;
                        tope--;
                    }
                    avanzamos = true;
                    break;
                }
            }

            if (!avanzamos) {
                visitado[actual] = false;
                longCamino--;
                tope--;
                if (tope < 0) break;
            }
        }
    }

    public int getTotalCaminos() { return totalCaminos; }

    public void imprimirResultados() {
        if (totalCaminos == 0) {
            System.out.println("  No existe ningun camino.");
        } else {
            System.out.println("Total: " + totalCaminos + " camino(s)");
            System.out.println("\n=== Camino mas corto ===");
            System.out.print("  Ruta: ");
            for (int i = 0; i < longCorto; i++) {
                System.out.print(nombres[caminoCorto[i]]);
                if (i < longCorto - 1) {
                    int desde = caminoCorto[i], hasta = caminoCorto[i + 1];
                    System.out.print(" -(" + pesos[desde][hasta] + ")-> ");
                }
            }
            System.out.println();
            System.out.println("  Peso total: " + pesoCorto);
        }
    }

    // Métodos privados internos a la lógica de búsqueda
    private void registrarCamino() {
        System.out.print("  Camino " + (++totalCaminos) + ": ");
        for (int i = 0; i < longCamino; i++) {
            System.out.print(nombres[camino[i]]);
            if (i < longCamino - 1) {
                int desde = camino[i], hasta = camino[i + 1];
                System.out.print(" -(" + pesos[desde][hasta] + ")-> ");
            }
        }
        System.out.println();

        int pesoActual = 0;
        for (int i = 0; i < longCamino - 1; i++)
            pesoActual += pesos[camino[i]][camino[i + 1]];

        if (totalCaminos == 1 || pesoActual < pesoCorto) {
            pesoCorto = pesoActual;
            longCorto = longCamino;
            for (int i = 0; i < longCamino; i++)
                caminoCorto[i] = camino[i];
        }
    }

    private void mostrarNodos() {
        System.out.print("  Nodos disponibles: ");
        for (int k = 0; k < n; k++)
            System.out.print(k + "=" + nombres[k] + "  ");
        System.out.println();
    }
}
