import java.util.HashMap;

public class Mod {
    public void most(int arr[]){
        HashMap<Integer,Integer> freq=new HashMap<>();
        int maxKey=-1;
        int maxFreq=-1;
        for(int i : arr){
            freq.put(i, freq.getOrDefault(i,0)+1);
        }
        for(int i : freq.keySet()){
            System.out.println(i +" "+ freq.get(i));
        }
        for(int i : freq.keySet()){
            int currentKey = i;
            int currentFreq=freq.get(i);
            if(maxFreq<currentFreq){
                maxFreq=currentFreq;
                maxKey=currentKey;
            }}
        System.out.println("The mode number is "+ maxKey);
        System.out.println("The mode number is appeared in total "+ maxFreq);
    }
}
