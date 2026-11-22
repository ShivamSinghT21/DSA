public class Unsorted {
    public int fs(int arr[]){
        int digit = arr[0];
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                digit=arr[i+1];
            }
        }
        return digit;
    }
}
