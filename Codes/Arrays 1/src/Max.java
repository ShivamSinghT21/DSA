public class Max {
    public int biggest(int arr[]){
        int biggest = arr[0];
        for(int i=1;i<arr.length;i++){
            if(biggest<arr[i]){
                biggest = arr[i+1];
            }
        }
        return biggest;
    }
}
