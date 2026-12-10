package JAVA.THREADS;

// MultiThreadiing : running multiple threads concurrently

public class MultiThreading {
    public static void main(String[] args) {
        long beg = System.currentTimeMillis();

        Thread1 count = new Thread1(); // when extend by Thread

        Thread2 thr2 = new Thread2(); // when implement Runnable
        Thread adder = new Thread(thr2);

        count.start();
        adder.start();

        try {
            count.join(); // main wait for finish of this thread
            adder.join(); // before executing another threads
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println((System.currentTimeMillis() - beg) + " ms!"); // ~880 ms, faster then one thread at a time
    }
}