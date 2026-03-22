class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void display() {
        System.out.println("Name: " + accountHolder);
        System.out.println("Account No: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class BankMain {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.accountHolder = "Rahul";
        b.accountNumber = 12345;
        b.balance = 1000;

        b.deposit(500);
        b.withdraw(300);

        b.display();
    }
}