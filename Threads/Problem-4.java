class Task extends Thread {
    int delay;
    String msg;

    Task(String msg, int delay) {
        this.msg = msg;
        this.delay = delay;
    }

    public void run() {
        try {
            System.out.println(msg + " State: " + getState());
            Thread.sleep(delay);
            System.out.println(msg + " Running");
        } catch (Exception e) {}
    }
}

public class Main {
    public static void main(String[] args) {

        Task t1 = new Task("Entry", 0);
        Task t2 = new Task("Question Paper", 5000);
        Task t3 = new Task("Attendance", 10000);
        Task t4 = new Task("Collection", 15000);

        t2.setPriority(10);
        t3.setPriority(8);
        t1.setPriority(5);
        t4.setPriority(7);

        t1.start(); t2.start(); t3.start(); t4.start();
    }
}