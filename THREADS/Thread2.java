package JAVA.THREADS;

public class Thread2 implements Runnable {
    @Override
    public void run() {
        long cnt = 0;
        for (long i = 0; i < 1000000000000000000l; i++) {
            cnt++;
        }
        System.out.println(cnt);
    }
}