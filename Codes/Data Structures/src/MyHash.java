import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
public class MyHash {
    HashMap<Integer, Integer> map = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    String ch;

    public void hashController() {
        System.out.println("Enter the operation you want to perform in the HashMap");
        System.out.println("1 for insert (Key-Value)\n2 for remove\n3 for display\n4 for size check");

        do {
            int ds = sc.nextInt();
            switch (ds) {
                case 1:
                    insertHash();
                    break;
                case 2:
                    removeHash();
                    break;
                case 3:
                    displayHash();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
        } while (ch.equalsIgnoreCase("y"));
    }

    public void insertHash(){
        System.out.println("Enter the number of element you want to add");
        int ele = sc.nextInt();
        for(int i = 0;i<ele;i++){
            int element = sc.nextInt();
            map.put(element,map.getOrDefault(element,0)+1);
        }
    }

    public void removeHash(){
        System.out.println("Which element you want to remove");
        int ele = sc.nextInt();
        map.remove(ele);
    }
    
    public void displayHash() {
        System.out.println("Elements in the HashMap are");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " -> Value: " + entry.getValue());
        }
    }
}
