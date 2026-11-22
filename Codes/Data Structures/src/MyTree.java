import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class MyTree {
    TreeMap<Integer, Integer> tm = new TreeMap<>();
    Scanner sc = new Scanner(System.in);
    String ch;

    public void treeController() {
        System.out.println("Enter the operation you want to perform in the Tree");
        System.out.println("1 for insert (Key-Value)\n2 for remove\n3 for display\n4 for size check");

        do {
            int op = sc.nextInt();
            switch (op) {
                case 1:
                    insertTree();
                    break;
                case 2:
                    removeTree();
                    break;
                case 3:
                    displayTree();
                    break;
                case 4:
                    sizeTree();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
        } while (ch.equalsIgnoreCase("y"));
    }

    public void insertTree() {
        System.out.println("Enter number of entries to insert");
        int count = sc.nextInt();
        for (int i = 0; i < count; i++) {
            System.out.println("Enter Key (Integer):");
            int key = sc.nextInt();
            System.out.println("Enter Value (Integer):");
            int val = sc.nextInt();
            tm.put(key, val);
        }
    }

    public void removeTree() {
        System.out.println("Enter the key you want to remove");
        int key = sc.nextInt();
        tm.remove(key);
    }

    public void displayTree() {
        System.out.println("Entries in TreeMap (Sorted by Key):");
        for (Map.Entry<Integer, Integer> entry : tm.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " -> Value: " + entry.getValue());
        }
    }

    public void sizeTree() {
        System.out.println("The size of the tree is");
        System.out.println(tm.size());
    }
}