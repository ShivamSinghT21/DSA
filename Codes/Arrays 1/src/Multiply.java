public class Multiply {
    public int[] mul(int a[]){
        int res[]=new int[a.length];
        for(int i=0;i<a.length;i++){
            res[i]=a[i]*10;
        }
        return res;
    }
}
