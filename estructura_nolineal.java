import java.util.*;

public class estructura_nolineal {
    public static void main(String[] args) {
        System.out.println("=== Estructuras No Lineales ===");

        System.out.println("\nHashSet:");
        Set<String> conjunto = new HashSet<>();
        conjunto.add("Rojo");
        conjunto.add("Verde");
        conjunto.add("Azul");
        System.out.println(conjunto);

        System.out.println("\nHashMap:");
        Map<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Uno");
        mapa.put(2, "Dos");
        mapa.put(3, "Tres");
        System.out.println(mapa);

        System.out.println("\nÁrbol Binario (inorden):");
        Nodo raiz = new Nodo(50);
        raiz.izq = new Nodo(30);
        raiz.der = new Nodo(70);
        raiz.izq.izq = new Nodo(20);
        raiz.izq.der = new Nodo(40);
        raiz.der.izq = new Nodo(60);
        raiz.der.der = new Nodo(80);
        inOrden(raiz);
    }

    static class Nodo {
        int valor;
        Nodo izq, der;
        Nodo(int val) { valor = val; }
    }

    static void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izq);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.der);
        }
    }
}