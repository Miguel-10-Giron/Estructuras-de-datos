import java.util.*;

public class estructura_lineal {
    public static void main(String[] args) {
        System.out.println("=== Estructuras Lineales ===");

        System.out.println("\nArray:");
        int[] arreglo = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arreglo));

        System.out.println("\nArrayList:");
        List<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.add("C");
        System.out.println(lista);

        System.out.println("\nQueue:");
        Queue<String> cola = new LinkedList<>();
        cola.add("Primero");
        cola.add("Segundo");
        cola.add("Tercero");
        System.out.println(cola);

        System.out.println("\nStack:");
        Stack<Integer> pila = new Stack<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println(pila);
    }
}