public class Switch {
    public int[] swap(int arr[]){
        int r=0;
        int switched[]=arr;
        r=arr[0];
        switched[0]=arr[arr.length-1];
        switched[arr.length-1]=r;
        return switched;
    }
}
