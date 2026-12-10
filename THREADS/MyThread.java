package JAVA.THREADS;

class Counter {
    private int cnt = 0; // shared resources for threads

    // synchronized : syncing threads so accessed by one thread at a time
    public synchronized void increment() {
        cnt++; // if not sync, multiple threads will access at same instant => wrong output
    }

    public int getCount() {
        return cnt;
    }
}

public class MyThread extends Thread {
    private Counter cnter;

    public MyThread(Counter cnter) {
        this.cnter = cnter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            cnter.increment();
        }
    }

    public static void main(String[] args) {
        Counter cnter = new Counter();

        MyThread t1 = new MyThread(cnter); // sharing same resources
        MyThread t2 = new MyThread(cnter);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
        }

        System.out.println(cnter.getCount());
    }
}