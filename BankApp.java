package HCL_Projects;
import java.io.*;
import java.util.Scanner;

/* ================= ABSTRACT CLASS ================= */
abstract class BankAccount implements Serializable {
    private int accNo;            // Encapsulation
    private String name;
    protected double balance;

    // Constructor
    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    // Getter (Encapsulation)
    public double getBalance() {
        return balance;
    }

    // Abstract method
    abstract void withdraw(double amt);

    // Method Overloading
    void deposit(double amt) {
        balance += amt;
    }

    void display() {
        System.out.println("Account No : " + accNo);
        System.out.println("Name       : " + name);
        System.out.println("Balance    : " + balance);
    }
}

/* ================= SAVINGS ACCOUNT ================= */
class SavingsAccount extends BankAccount {

    SavingsAccount(int a, String n, double b) {
        super(a, n, b);
    }

    // Method Overriding
    void withdraw(double amt) {
        if (balance >= amt)
            balance -= amt;
        else
            System.out.println("Insufficient Balance");
    }
}

/* ================= CURRENT ACCOUNT ================= */
class CurrentAccount extends BankAccount {

    CurrentAccount(int a, String n, double b) {
        super(a, n, b);
    }

    void withdraw(double amt) {
        balance -= amt; // Overdraft allowed
    }
}

/* ================= MAIN CLASS ================= */
public class BankApp {

    static final String FILE = "bank.dat";

    // Save object to file
    static void save(BankAccount acc) throws Exception {
        ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(FILE));
        out.writeObject(acc);
        out.close();
    }

    // Load object from file
    static BankAccount load() throws Exception {
        ObjectInputStream in =
                new ObjectInputStream(new FileInputStream(FILE));
        BankAccount acc = (BankAccount) in.readObject();
        in.close();
        return acc;
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BankAccount acc;

        File f = new File(FILE);

        // Create account if file not present
        if (!f.exists()) {
            System.out.println("1. Savings Account");
            System.out.println("2. Current Account");
            System.out.print("Choose Account Type: ");
            int type = sc.nextInt();

            acc = (type == 1)
                    ? new SavingsAccount(101, "User", 1000)
                    : new CurrentAccount(102, "User", 1000);

            save(acc);
        }

        // Runtime Polymorphism
        acc = load();

        int ch;
        do {
            System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.Details 5.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    acc.deposit(sc.nextDouble());
                    save(acc);
                    break;

                case 2:
                    acc.withdraw(sc.nextDouble());
                    save(acc);
                    break;

                case 3:
                    System.out.println("Balance: " + acc.getBalance());
                    break;

                case 4:
                    acc.display();
                    break;

                case 5:
                    System.out.println("Thank You!");
            }
        } while (ch != 5);

        sc.close();
    }
}
