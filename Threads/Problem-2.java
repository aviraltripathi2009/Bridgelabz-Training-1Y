class Device extends Thread {

    String name;
    int time;

    Device(String name, int time) {
        this.name = name;
        this.time = time;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " -> " + System.currentTimeMillis());
            try { Thread.sleep(time); } catch (Exception e) {}
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Device t1 = new Device("Temperature", 5000);
        Device t2 = new Device("Camera", 3000);
        Device t3 = new Device("Light", 4000);
        Device t4 = new Device("Door", 6000);

        t2.setPriority(10); // Security
        t1.setPriority(7);
        t3.setPriority(5);
        t4.setPriority(5);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}