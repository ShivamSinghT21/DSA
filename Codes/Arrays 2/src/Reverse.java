public class Reverse {
    public int[] reverse(int org[]){
        int i=0,j=org.length-1;
        int arr[]= new int[org.length];
        for(i = 0;i<org.length;i++){
            arr[i]=org[j];
            j--;
        }
        return arr;
    }
}
