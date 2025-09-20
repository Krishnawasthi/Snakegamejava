import java.util.*;
public class clone {
    static void changearray(int[] arr){
        for(int i= 0; i<arr.length;i++){
            arr[i]=0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of array : ");
        int n = sc.nextInt();
         int [] arr = new int [n];
//         arr[0]=5;
//         arr[1]=7;
//         arr[2]=8;
        System.out.println(("enter " +n+" elements in array : "));
        for(int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        for(int i = 0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
         changearray(arr);
    }
}
