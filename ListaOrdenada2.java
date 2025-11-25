// src/ListaOrdenada.java
import java.util.*;

public class ListaOrdenada2 {
    static class Item {
        final String name;
        final double value;
        Item(String name, double value) { this.name = name; this.value = value; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer n = null;
        try {
            while (n == null) {
                System.out.print("Ingrese el tamaño de la lista: ");
                if (!sc.hasNextLine()) return;
                String line = sc.nextLine().trim();
                try {
                    n = Integer.parseInt(line);
                    if (n < 0) {
                        System.out.println("El tamaño no puede ser negativo. Intente de nuevo.");
                        n = null;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Ingrese un número entero para el tamaño.");
                }
            }

            List<Item> items = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                System.out.print("Elemento " + (i + 1) + " - Ingrese nombre: ");
                if (!sc.hasNextLine()) return;
                String nombre = sc.nextLine().trim();

                Double num = null;
                while (num == null) {
                    System.out.print("Elemento " + (i + 1) + " - Ingrese número: ");
                    if (!sc.hasNextLine()) return;
                    String s = sc.nextLine().trim();
                    try {
                        num = Double.parseDouble(s);
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Ingrese un número (puede tener decimales):");
                    }
                }
                items.add(new Item(nombre, num));
            }

            items.sort(Comparator.comparingDouble((Item it) -> it.value).reversed());

            System.out.println();
            System.out.println("Lista ordenada (mayor a menor por número):");
            int idx = 1;
            for (Item it : items) {
                String display = (it.value % 1 == 0) ? String.valueOf((long) it.value) : String.valueOf(it.value);
                System.out.println(idx++ + ". " + it.name + " - " + display);
            }
        } finally {
            sc.close();
        }
    }
}
