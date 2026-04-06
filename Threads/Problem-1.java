c
class BankAccount implements Runnable {

    String type;

    BankAccount(String type) {
        this.type = type;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(
                Thread.currentThread().getName() + 
                " - " + type + 
                " - Priority: " + Thread.currentThread().getPriority()
            );

            try {
                Thread.sleep(2000);
            } catch (Exception e) {}
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Thread t1 = new Thread(new BankAccount("Premium"), "User1");
        Thread t2 = new Thread(new BankAccount("Regular"), "User2");
        Thread t3 = new Thread(new BankAccount("Basic"), "User3");

        t1.setPriority(10);
        t2.setPriority(5);
        t3.setPriority(1);

        t1.start();
        t2.start();
        t3.start();
    }
}
