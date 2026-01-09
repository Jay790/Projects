package HCL_Projects;
import java.io.*;
import java.util.Scanner;


abstract class BankAccount implements Serializable {
    private int accNo;            
    private String name;
    protected double balance;

   
    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

   
    public double getBalance() {
        return balance;
    }

   
    abstract void withdraw(double amt);

    
    void deposit(double amt) {
        balance += amt;
    }

    void display() {
        System.out.println("Account No : " + accNo);
        System.out.println("Name       : " + name);
        System.out.println("Balance    : " + balance);
    }
}


class SavingsAccount extends BankAccount {

    SavingsAccount(int a, String n, double b) {
        super(a, n, b);
    }

  
    void withdraw(double amt) {
        if (balance >= amt)
            balance -= amt;
        else
            System.out.println("Insufficient Balance");
    }
}


class CurrentAccount extends BankAccount {

    CurrentAccount(int a, String n, double b) {
        super(a, n, b);
    }

    void withdraw(double amt) {
        balance -= amt; 
    }
}


public class BankApp {

    static final String FILE = "bank.dat";

    
    static void save(BankAccount acc) throws Exception {
        ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(FILE));
        out.writeObject(acc);
        out.close();
    }

    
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
