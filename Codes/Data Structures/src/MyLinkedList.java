import java.util.LinkedList;
import java.util.Scanner;

public class MyLinkedList {
    LinkedList<Integer> list = new LinkedList<>();
    Scanner sc = new Scanner(System.in);
    String ch;

    public void linkedListController() {
        System.out.println("Enter the operation you want to perform in the linked list");
        System.out.println("1 for insert\n2 for remove\n3 for display\n4 for size check");

        do {
            int ds = sc.nextInt();
            switch (ds) {
                case 1:
                    insertList();
                    break;
                case 2:
                    removeList();
                    break;
                case 3:
                    displayList();
                    break;
                case 4:
                    sizeList();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
        } while (ch.equalsIgnoreCase("y"));
    }

    public void insertList() {
        System.out.println("Enter the number of elements you want to insert");
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            System.out.println("Enter the element");
            int element = sc.nextInt();
            list.add(element);
        }
    }

    public void removeList() {
        System.out.println("Enter the index you want to delete");
        int idx = sc.nextInt();
        list.remove(idx);
    }

    public void displayList() {
        System.out.println("Elements in the linked list are");
        for (int ele : list) {
            System.out.println(ele);
        }
    }

    public void sizeList() {
        System.out.println("The size of the linked list is");
        System.out.println(list.size());
    }
}