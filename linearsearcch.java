public class linearsearcch {
    public static int Lsearch(int number[], int key) {
        for (int i = 0; i < number.length; i++) {
            if (number[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int number[] = {12, 14, 23, 3, 67, 48, 98, 99};
        int key = 48;
        int index = Lsearch(number, key);

        if (index == -1) {
            System.out.println("key not found");
        } else {
            System.out.println("ket found at the index : " + index);
        }
    }
}

