public class Sorting {
    public int[] Sort(int arr[]){

        //Bubble sort
        // for(int i=0;i<arr.length-1;i++){
        //     for(int j=0;j<arr.length-1-i;j++){
        //     if(arr[j]>arr[j+1]){
        //         int temp=arr[j+1];
        //         arr[j+1]=arr[j];
        //         arr[j]=temp;
        //     }
        // }}
        int i=0;
        int j=arr.length-1;
        //swap method
        while(i<=j){
            if(arr[i]==1&&arr[j]==0){
                arr[j]=1;
                arr[i]=0;
                i++;
                j--;
            }
            else if(arr[i]==0){
                i++;
            }else{
                j--;
            }
        }
        return arr;
    }
}
