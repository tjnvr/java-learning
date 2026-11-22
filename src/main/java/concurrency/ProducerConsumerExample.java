package concurrency;

import lombok.val;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ProducerConsumerExample {

    public static void main(String[] args) {
        val queue = new LinkedBlockingQueue<String>();
        (new Thread(new Producer(queue))).start();
        (new Thread(new Consumer(queue))).start();
    }
}
