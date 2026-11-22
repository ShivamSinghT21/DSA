import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String ch;
        int[] arr = new int[10];
        
           do{

            System.out.println("Enter the values in the array");
            for(int i = 0 ; i <arr.length;i++){
                System.out.println("Enter element at"+i);
                arr[i]=sc.nextInt();
            }
            
            System.out.println("Choose the sorting algo you want to use");
            int ds = sc.nextInt();
            switch (ds) {
                case 1:
                    BubbleSort bub = new BubbleSort();
                    bub.bubbleSort(arr);
                    break;
                case 2:
                   SelectionSort sel = new SelectionSort();
                    sel.selectionSort(arr);
                    break;
                case 3:
                    MergeSort mer = new MergeSort();
                    mer.mergeSort(arr,0,arr.length);
                    break;
                case 4:
                    QuickSort qui = new QuickSort();
                    qui.quickSort(arr,0,arr.length);
                    break;
                case 5:
                   InsertionSort  ins= new InsertionSort();
                    ins.insertionSort(arr);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue(y)");
            ch = sc.next();
            }while(ch.equalsIgnoreCase("y"));
    }

}

