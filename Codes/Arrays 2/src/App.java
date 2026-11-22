public class App {
    public static void main(String[] args){


        //reverse an array
        int arr[] ={1,2,3,4,5,6,7,8,9};
        Reverse rev = new Reverse();
        int reverse[]=rev.reverse(arr);
        System.out.println("Reversed array is ");
        for(int i : reverse){
            System.out.print(" "+i);
        }

        //Shifting element by 1 position
        Shift sh=new Shift();
        int[] shifted = sh.shifting(arr);
        System.out.println("\nThe array after shifting is");
        for(int i : shifted){
            System.out.print(" "+i);
        }

        //Switch ends
        Switch swap=new Switch();
        int[] swapped=swap.swap(arr);
        System.out.println("\nSwapped ends result");
        for(int i : swapped){
            System.out.print(" "+i);
        }

        //mod of array
        Mod md = new Mod();
        int mode[]={4,6,4,3,7,9,4,6};
        md.most(mode);
    }
}
