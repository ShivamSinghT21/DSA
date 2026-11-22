public class Shift {
    public int[] shifting(int arr[]){
        int[] shifted = new int[arr.length];
        shifted[0]=arr[arr.length-1];
        for(int i=1;i<arr.length;i++){
            shifted[i]=arr[i-1];
        }
        return shifted;
    }
}
