import java.util.Scanner;

public class Bank_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("______menu_____");
        System.out.println("1.SavingAccount");
        System.out.println("2.CurrentAccount");
        System.out.println("Enter your Option");
        int op = sc.nextInt();

        BankAccount acc;
        switch (op) {
            case 1: acc = new SavingAccount(); break;
            case 2: acc = new CurrentAccount(); break;
            default:
                System.out.println("invalid option");
                return;
        }

        System.out.println("---------menu--------");
        System.out.println("1.Deposit");
        System.out.println("2.Withdraw");
        System.out.println("3.Balance");
        int z = sc.nextInt();

        switch (z) {
            case 1:
                System.out.println("enter amount to deposit: ");
                acc.deposit(sc.nextInt());
                acc.getbalance();
                break;
            case 2:
                System.out.println("enter amount to withdraw: ");
                acc.withdraw(sc.nextInt());
                acc.getbalance();
                break;
            case 3:
                acc.getbalance();
                break;
            default:
                System.out.println("invalid option");
        }
    }
}

abstract class BankAccount {
    String A_name;
    protected int balance;

    void deposit(int a) { balance += a; }
    abstract void withdraw(int b);
    void getbalance() { System.out.println(balance); }
}

class SavingAccount extends BankAccount {
    void withdraw(int b) {
        if (b > 50000) {
            System.out.println("Saving account withdraw limit reached");
        } else if (b > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= b;
        }
    }
}

class CurrentAccount extends BankAccount {
    void withdraw(int b) {
        balance -= b;
    }
}
