/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuragrafos;

/**
 *
 * @author dairo
 */
public class GrafoDirigido extends Grafo {

    public GrafoDirigido(int n) {
        super(n);
    }

    @Override
    protected void agregarArista(int i, int j, int peso) {
        adj[i][j]   = 1;
        pesos[i][j] = peso;
    }
}
