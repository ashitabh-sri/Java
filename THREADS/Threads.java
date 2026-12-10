package JAVA.THREADS;

// Threads : smallest unit of execution of program, share same resources

public class Threads {
    public static void main(String[] args) { // Main Thread
        long beg = System.currentTimeMillis(); // current time in milliseconds

        // Thread 1
        long sum = 0;
        for (int i = 0; i < 1000000000; i++) {
            sum += i;
        }
        System.out.println(sum);

        // Thread 2
        long cnt = 0;
        for (long i = 0; i < 1000000000000000000l; i++) {
            cnt++;
        }
        System.out.println(cnt);

        // Both threads run separately one by one

        System.out.println((System.currentTimeMillis() - beg) + "ms!"); // total time taken, ~1100 ms
    }
}