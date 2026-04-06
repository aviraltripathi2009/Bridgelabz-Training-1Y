class Ticket extends Thread {
    int id;

    Ticket(int id, int p, String name) {
        super(name);
        this.id = id;
        setPriority(p);
    }

    public void run() {
        int t = (int)(Math.random() * 5 + 1);

        System.out.println("Start Ticket " + id +
                " | " + getName() +
                " | Priority: " + getPriority());

        try { Thread.sleep(t * 1000); } catch (Exception e) {}

        System.out.println("Done Ticket " + id);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        long start = System.currentTimeMillis();

        Ticket[] t = {
            new Ticket(1,10,"A1"), new Ticket(2,4,"A2"),
            new Ticket(3,2,"A3"), new Ticket(4,1,"A4"),
            new Ticket(5,10,"A5"), new Ticket(6,4,"A6"),
            new Ticket(7,2,"A7"), new Ticket(8,1,"A8"),
            new Ticket(9,10,"A9"), new Ticket(10,4,"A10")
        };

        for (Ticket x : t) x.start();
        for (Ticket x : t) x.join();

        System.out.println("Total Time: " +
                (System.currentTimeMillis() - start) + " ms");
    }
}