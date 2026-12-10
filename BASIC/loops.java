package JAVA.NOTES;

public class loops {
    public static void main(String[] args) {
        int a = 2;
        // While Loop
        while (a % 2 == 0) {
            System.out.println(a);
            a++;
        }

        // For Loop
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }

        int b = 11;
        // Do-while Loop
        do {
            System.out.println(b);
            b++;
        } while (b % 3 == 0);

        int[] arr = { 4, 6, 2, 6, 7 };
        // For-each Loop / Range Loop
        for (int val : arr) {
            System.out.println(val);
        }
    }
}