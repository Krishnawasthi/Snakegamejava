import java.util.*;
public class pattern {
    public static void main(String[] args) {
        int arr[] = {3, 2, 7, 2, 9, 5};
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {

                largest = arr[i];
                System.out.println("largest element " + largest);
            }


        }

    }
}