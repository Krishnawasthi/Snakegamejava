import java.sql.SQLOutput;
import java.util.Scanner;
public class doctorfee {
    public static int binarysearch(int arr[], int key){
int start = 0;
int end = arr.length-1;
 while(start<=end){
     int mid = (start+end)/2;
      if(arr[mid]==key){
          return mid;
      }
      else if(arr[mid]<key){
          start = mid+1;
      }
      else{
          end = mid-1;
      }
 }


return -1;
    }

    public static void main(String[] args) {
        int arr[]= {1,8,9,11,12,45,56,98};
        int  key = 56;

        System.out.println("index for key is "+ binarysearch(arr,key));

    }
}
