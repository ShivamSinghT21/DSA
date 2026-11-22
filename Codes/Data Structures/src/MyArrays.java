import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class MyArrays {
    private List<Integer> arr = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    String ch;
    public void arrController(){
        System.out.println("Enter the operation you want to perform in the array");
        System.out.println("Enter the type operaton you want to use \n1 for insert\n2 for remove\n3 for display\n4 for size check");
          
           do{
            int ds = sc.nextInt();
            switch (ds) {
                case 1:insertArr();
                    break;
                case 2:removeArr();
                    break;
                case 3:displayArr();
                    break;
                case 4:sizeArr();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
            }while(ch.equalsIgnoreCase("y"));
    }


    public void insertArr() {
        System.out.println("Enter the number of elements you want to insert");
        int ele = sc.nextInt();
        for (int i = 0; i < ele; i++) {
            System.out.println("Enter the element");
            int element = sc.nextInt();
            arr.add(element);
        }
    }
    public void removeArr() {
        System.out.println("Enter the element index you want to delete");
        int remele= sc.nextInt();
        arr.remove(remele);
    }
    public void displayArr(){
        System.out.println("Elements in the array are");
        for(int ele : arr){
            System.out.println(ele);
        }
    }
    public void sizeArr(){
        System.out.println("The size of the array is");
        System.out.println(arr.size());
    }
}
