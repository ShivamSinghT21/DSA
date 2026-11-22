import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String ch;

        do {
            System.out.println("\nSelect the data structure you want to use:");
            System.out.println("1 for Array\n2 for LinkedList\n3 for Stack\n4 for Queue\n5 for Tree\n6 for HashMap");
            System.out.print("Enter choice: ");
            int ds = sc.nextInt();

            switch (ds) {
                case 1:
                    MyArrays myArr = new MyArrays();
                    myArr.arrController();
                    break;
                case 2:
                    MyLinkedList myLL = new MyLinkedList();
                    myLL.linkedListController();
                    break;
                case 3:
                    MyStack myStk = new MyStack();
                    myStk.stackController();
                    break;
                case 4:
                    MyQueue myQue = new MyQueue();
                    myQue.queueController();
                    break;
                case 5:
                    MyTree myTree = new MyTree();
                    myTree.treeController();
                    break;
                case 6:
                    MyHash myHash = new MyHash();
                    myHash.hashController();
                    break;
                default:
                    System.out.println("Invalid choice");
            }

            System.out.println("\nDo you want to choose another data structure? (y/n)");
            ch = sc.next();
        } while (ch.equalsIgnoreCase("y"));

        sc.close();
        System.out.println("Exiting program.");
    }
}