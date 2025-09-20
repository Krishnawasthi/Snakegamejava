
import java.util.Scanner;
public class pairsum {
         static int  pairSum(int[] arr ,  int n ,int target){
             int count = 0;
             for(int i=0;i<n;i++){
                 for(int j=i+1;j<n;j++){
                     System.out.println(" ( " + arr[i] + " , "+ arr[j] + " ) ");

             int sum  =  arr[i]+arr[j];
             if(sum == target){
                 count++;

             }

                 }

             }
             return count;

         }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array(n):");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter " + n + " number in array: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("enter target value:");
        int target = sc.nextInt();
        System.out.println(target);
        int a =   pairSum(arr,n,target);
        System.out.println( " target value matched at point : " + a);
    }
}
