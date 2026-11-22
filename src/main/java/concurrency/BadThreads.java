package concurrency;

import lombok.val;

public class BadThreads {

    static String message;

    private static class CorrectorThread
        extends Thread {

        public void run() {
            try {
                sleep(1000);
            } catch (InterruptedException e) {
            }
            // Key statement 1:
            message = "Mares do eat oats.";
        }
    }

    public static void main(String args[]) throws InterruptedException {
        val th1 = new CorrectorThread();
        th1.start();
        message = "Mares do not eat oats.";
        th1.join();
        // Key statement 2:
        System.out.println(message);
    }
}
