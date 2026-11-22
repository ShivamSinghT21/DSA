import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MyQueue {
    Queue<Integer> queue = new LinkedList<>();
    Scanner sc = new Scanner(System.in);
    String ch;

    public void queueController() {
        System.out.println("Enter the operation you want to perform in the queue");
        System.out.println("1 for insert\n2 for remove\n3 for display\n4 for size check");

        do {
            int ds = sc.nextInt();
            switch (ds) {
                case 1:
                    insertQueue();
                    break;
                case 2:
                    removeQueue();
                    break;
                case 3:
                    displayQueue();
                    break;
                case 4:
                    sizeQueue();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
        } while (ch.equalsIgnoreCase("y"));
    }

    public void insertQueue() {
        System.out.println("Enter the number of elements you want to insert");
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            System.out.println("Enter the element");
            int element = sc.nextInt();
            queue.add(element);
        }
    }

    public void removeQueue() {
        System.out.println("Removing element: " + queue.poll());
    }

    public void displayQueue() {
        System.out.println("Elements in the queue are");
        for (int ele : queue) {
            System.out.println(ele);
        }
    }

    public void sizeQueue() {
        System.out.println("The size of the queue is");
        System.out.println(queue.size());
    }
}