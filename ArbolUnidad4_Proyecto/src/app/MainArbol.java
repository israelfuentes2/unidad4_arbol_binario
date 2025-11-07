package app;

import logic.Conversor;
import model.ConversionRecord;
import tree.BinarySearchTree;

import java.util.TreeMap;
import java.util.Scanner;

public class MainArbol {
    private static final Scanner sc = new Scanner(System.in);
    private static final BinarySearchTree bst = new BinarySearchTree();
    private static final TreeMap<Integer, ConversionRecord> treeMap = new TreeMap<>();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1" -> insertConversion();
                case "2" -> searchNumber();
                case "3" -> showInOrder();
                case "4" -> showPreOrder();
                case "5" -> showPostOrder();
                case "6" -> showLevelOrder();
                case "7" -> showAsciiTree();
                case "8" -> compareWithTreeMap();
                case "9" -> { System.out.println("Saliendo..."); return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nARBOL BINARIO DE BUSQUEDA - MENÚ");
        System.out.println("1. Convertir número e insertar en ABB");
        System.out.println("2. Buscar número en ABB");
        System.out.println("3. Recorrido InOrder");
        System.out.println("4. Recorrido PreOrder");
        System.out.println("5. Recorrido PostOrder");
        System.out.println("6. Recorrido LevelOrder");
        System.out.println("7. Mostrar árbol (ASCII)");
        System.out.println("8. Comparación con TreeMap (nativo)");
        System.out.println("9. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void insertConversion() {
        System.out.print("Ingrese número decimal: ");
        try {
            int num = Integer.parseInt(sc.nextLine().trim());
            var rec = Conversor.convertirCompleto(num);
            bst.insert(rec);
            treeMap.put(rec.numeroOriginal(), rec);
            System.out.println("Insertado: " + rec);
        } catch (NumberFormatException ex) {
            System.out.println("Entrada inválida.");
        }
    }

    private static void searchNumber() {
        System.out.print("Número a buscar: ");
        try {
            int num = Integer.parseInt(sc.nextLine().trim());
            boolean found = bst.search(num);
            System.out.println(found ? "Encontrado en ABB." : "No encontrado en ABB.");
            var rec = treeMap.get(num);
            System.out.println(rec != null ? "En TreeMap: " + rec : "No en TreeMap.") ;
        } catch (NumberFormatException ex) {
            System.out.println("Entrada inválida.");
        }
    }

    private static void showInOrder() {
        var list = bst.inOrder();
        if (list.isEmpty()) { System.out.println("ABB vacío."); return; }
        System.out.println("InOrder (ascendente):");
        list.forEach(System.out::println);
    }

    private static void showPreOrder() {
        var list = bst.preOrder();
        if (list.isEmpty()) { System.out.println("ABB vacío."); return; }
        System.out.println("PreOrder:");
        list.forEach(System.out::println);
    }

    private static void showPostOrder() {
        var list = bst.postOrder();
        if (list.isEmpty()) { System.out.println("ABB vacío."); return; }
        System.out.println("PostOrder:");
        list.forEach(System.out::println);
    }

    private static void showLevelOrder() {
        var list = bst.levelOrder();
        if (list.isEmpty()) { System.out.println("ABB vacío."); return; }
        System.out.println("LevelOrder (por niveles):");
        list.forEach(System.out::println);
    }

    private static void showAsciiTree() {
        if (bst.size() == 0) { System.out.println("ABB vacío."); return; }
        System.out.println("\nÁrbol (ASCII, orientado sideways):");
        bst.printAsciiTree();
        System.out.println("Altura: " + bst.height() + " — ¿Balanceado? " + bst.isBalanced());
    }

    private static void compareWithTreeMap() {
        System.out.println("\nComparación ABB vs TreeMap (nativo):");
        System.out.println("ABB size: " + bst.size() + ", TreeMap size: " + treeMap.size());
        System.out.println("TreeMap (primeras entradas):");
        treeMap.entrySet().stream().limit(10).forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));
    }
}
