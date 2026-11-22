package concurrency;

import lombok.val;

import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable {
    private final BlockingQueue<String> queue;

    public Consumer(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    public void run() {
        Random random = new Random();
        while (!queue.isEmpty()) {
            try {
                val message = queue.take();
                if (message.equals("DONE")) {
                    return;
                }
                System.out.format("MESSAGE RECEIVED: %s%n", message);
                try {
                    Thread.sleep(random.nextInt(5000));
                } catch (InterruptedException e) {
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
