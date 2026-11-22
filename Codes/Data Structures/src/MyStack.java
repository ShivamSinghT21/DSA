import java.util.Stack;
import java.util.Scanner;
public class MyStack {
    Stack<Integer> stk = new Stack<>();
    Scanner sc = new Scanner(System.in);
    String ch;
    public void stackController(){
        System.out.println("Enter the operation you want to perform in the array");
         System.out.println("Enter the type operaton you want to use \n1 for insert\n2 for remove\n3 for display\n4 for size check");
           do{
            int ds = sc.nextInt();
            switch (ds) {
                case 1:insertStk();
                    break;
                case 2:removeStk();
                    break;
                case 3:displayStk();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
            }while(ch.equalsIgnoreCase("y"));
    }

    public void insertStk(){
        System.out.println("Enter the number of elements you want to push in the stack");
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            System.out.println("Enter the element");
            int element = sc.nextInt();
            stk.push(element);
        }
    }
    
    public void removeStk() {
        System.out.println("Popping the top element" + stk.peek());
        stk.pop();
    }
    public void displayStk(){
        System.out.println("Elements in the array are");
        for(int ele : stk){
            System.out.println(ele);
        }
    }
    
}
