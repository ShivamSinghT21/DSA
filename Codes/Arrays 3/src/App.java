public class App {
    public static void main(String[] args) throws Exception {
        
        //Sort bubble
        int arr[]={1,0,0,1,0,1,1,0,0,1};
        Sorting sort = new Sorting();
        int[] sortArr = sort.Sort(arr);
        for(int i : sortArr){
            System.out.println(" "+i);
        }

    }
}
