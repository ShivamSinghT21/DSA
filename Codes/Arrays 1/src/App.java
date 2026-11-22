public class App {
    public static void main(String[] args) throws Exception {


        //Average
        int[] Arr={1,4,6,2,7,7,8,67,45,65};
        Average arr = new Average();
        int average = arr.avg(Arr);
        System.out.println("The average is "+ average);


        //multiply each ele by 10
        Multiply multi = new Multiply();
        int[] multiply =multi.mul(Arr);
        System.out.println("After multiplying by 10 result is ");
        for (int x : multiply) {
            System.out.print(x + " ");
        }


        //Linear search
        Linear lin = new Linear();
        int search = lin.lsearch(Arr);
        if(search==-1){
            System.out.println("Element not found");
        }else{
            System.out.println("Element is present at location "+ search);
        }


        //Max element 
        Max max = new Max();
        int biggest = max.biggest(Arr);
        System.out.println("The max element is " + biggest);

        //finding first unsorted element 
        int uns[]={1,3,4,6,8,12,4,66};
        Unsorted unc = new Unsorted();
        int notInOrder = unc.fs(uns);
        System.out.println("The element not in order is "+ notInOrder);

    }
}
