import java.util.*;
public class App {
    public static void main(String[] args) throws Exception {

       // System.out.println("Hello, World!");
    //    Scanner input = new Scanner(System.in);
    //    //byte b=10;
    //    System.out.println("Enter the Arr size");
    // //    int a= input.nextInt();
    // //    int[] arrList = new int[a];
    // //    for(int i=0;i<a;i++)arrList[i]=input.nextInt();

        //findFirstNsec(arrList);5
        System.out.println(3/2);


       
       
    }
    public static void findFirstNsec(int[] arr){
        int minN=Integer.MAX_VALUE;
        int seMinN=Integer.MAX_VALUE;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]< minN){
                seMinN =  minN;
                minN=arr[i];
            }
            else if(arr[i]<seMinN){
                seMinN =arr[i];
            }

        }
        System.out.println("min-->>"+minN);
        System.out.println("sec min-->>"+seMinN);
    }

    
}
