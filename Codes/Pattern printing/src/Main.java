public class Main{
    public static void main(String[] args) {
        int i=0,j=0,k=1;
       for(i=0;i<=3;i++){
           for(j=0;j<=3-i;j++)
               System.out.print(" ");
           for(k=1;k<=2*i-1;k++)
               System.out.print("*");
           System.out.println();
       }
       System.out.println();

       for(i=0;i<=3;i++){
           for(k=0;k<=i;k++)
               System.out.print(" ");
           for(j=0;j<=2*3-2*i;j++)
               System.out.print("*");
           System.out.println();
       }

       for(i=0;i<=6;i++){
           if(i==0||i==6){
               for(j=0;j<=6;j++)
                   System.out.print("*");
           }else{
               for(j=0;j<=6;j++){
                   if(j==0||j==6)
                       System.out.print("*");
                   else
                       System.out.print(" ");
               }
           }
           System.out.println();}

        for(i=0;i<=5;i++){
            for(j=0;j<=i;j++){
                System.out.print(k);
                k=k+1;
            }
            System.out.println();
        }


    }
}