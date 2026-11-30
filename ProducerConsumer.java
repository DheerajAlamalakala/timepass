import java.util.Scanner;
class ProducerConsumer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //System.out.println("Enter the buffer capacity: ");
        int capacity = scanner.nextInt();
        Buffer buffer = new Buffer(capacity); 
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);
        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);
        producerThread.start();
        consumerThread.start();
    }
}

class Buffer {
    private int[] buffer;
    private int count;
    private int in;
    private int out;
    private int capacity;
    public Buffer(int capacity) {
        this.capacity = capacity;
        this.buffer = new int[capacity];
        this.count = 0;
        this.in = 0;
        this.out = 0;
    }
    public synchronized void produce(int value) throws InterruptedException {
        while (count == capacity) {
            wait();
        }
        buffer[in] = value;
        in = (in + 1) % capacity;
        count++;
        System.out.println("Produced " + value);
        notifyAll();
    }
    public synchronized int consume() throws InterruptedException {
        while (count == 0) {
            wait();
        }
        int value = buffer[out];
        out = (out + 1) % capacity;
        count--;
        System.out.println("Consumed " + value);
        notifyAll();
        return value;
    }
}
class Producer implements Runnable {
    private Buffer buffer;
    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }
    @Override
    public void run() {
        int value = 0;
        while (true) {
            try {
                buffer.produce(value++);
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
class Consumer implements Runnable {
    private Buffer buffer;
    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }
    public void run() {
        while (true) {
            try {
                buffer.consume();
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

