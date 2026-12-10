package JAVA.NOTES;

public class array {
    public static void main(String[] args) {
        // Declaration of Array
        int[] arr = new int[5]; // making new object of size 5
        arr[0] = 2; // initialization or updation
        arr[1] = 6;
        arr[2] = 7;
        arr[3] = 1;
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }

        int[] arr1 = { 4, 6, 2, 6, 7 }; // direct initialization of array
        // For-each Loop / Range Loop
        for (int val : arr1) {
            System.out.println(val);
        }
    }
}