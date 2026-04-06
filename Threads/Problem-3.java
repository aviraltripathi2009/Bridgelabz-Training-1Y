class Order implements Runnable {
    int id, time;

    Order(int id, int time) {
        this.id = id;
        this.time = time;
    }

    public void run() {
        long start = System.currentTimeMillis();

        System.out.println("Order " + id + " Picked by " + Thread.currentThread().getName());
        try { Thread.sleep(time * 1000); } catch (Exception e) {}

        System.out.println("Order " + id + " In Transit");
        try { Thread.sleep(time * 1000); } catch (Exception e) {}

        System.out.println("Order " + id + " Delivered");

        System.out.println("Time: " + (System.currentTimeMillis() - start) + " ms\n");
    }
}

public class Main {
    public static void main(String[] args) {

        Thread t1 = new Thread(new Order(1, 2), "A1");
        Thread t2 = new Thread(new Order(2, 3), "A2");
        Thread t3 = new Thread(new Order(3, 2), "A3");
        Thread t4 = new Thread(new Order(4, 4), "A4");
        Thread t5 = new Thread(new Order(5, 3), "A5");

        t1.setPriority(10); // Express
        t2.setPriority(5);
        t3.setPriority(3);
        t4.setPriority(10);
        t5.setPriority(5);

        t1.start(); t2.start(); t3.start(); t4.start(); t5.start();
    }
}