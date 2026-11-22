import java.util.Scanner;
public class Linear {
    public int lsearch(int a[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter the element you want to find");
        int find = sc.nextInt();
        for(int i=0;i<a.length;i++){
            if(a[i]==find){
                return(i++);
            }
        }
        return -1;
    }
}
