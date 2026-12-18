import java.util.Scanner;
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
       System.out.println("______menu_____");
       System.out.println("1.SavingAccount");
       System.out.println("2.CurreentAccount");
       System.out.println("Enter your Option");
       int op = sc.nextInt();

       switch(op){
        case 1: SavingAccount sa = new SavingAccount();
                System.out.println("---------menu--------");
                System.out.println("1.Deposit");
                System.out.println("2.withdraw");
                System.out.println("3.balance");
                int z =sc.nextInt();

                switch(z){
                    case 1:System.out.println("enter a amount to deposit: ");
                        int a=sc.nextInt();
                        sa.deposit(a);
                    case 2:System.out.println("enter a amount to withdraw: ");
                        int b=sc.nextInt();
                        sa.withdraw(b);
                    case 3:sa.getbalance();
                    default:System.out.println("invalid option");
                    break;
                }
        case 2: CurrentAccount ca  = new CurrentAccount();
                System.out.println("---------menu--------");
                System.out.println("1.Deposit");
                System.out.println("2.withdraw");
                System.out.println("3.balance");
                int x =sc.nextInt();

                switch(x){
                    case 1:System.out.println("enter a amount to deposit: ");
                        int a=sc.nextInt();
                        ca.deposit(a);
                    case 2:System.out.println("enter a amount to withdraw: ");
                        int b=sc.nextInt();
                        ca.withdraw(b);
                    case 3:ca.getbalance();
                    default:System.out.println("invalid option");
                    break;
                }        
       }


    }
    
}

class BankAccount{
    String A_name;
    private int balance;

    void deposit(int a){}
    void withdraw(int b){}


}
class SavingAccount extends BankAccount{
   int balance;
    void  getbalance(){
        this.balance = balance;
        System.out.println(this.balance);
   }
    void deposit(int a){
        balance = this.balance + a;
    }
    void withdraw(int b){
        if(b >= 50000){
            System.out.println("Saving account withdraw limit reach");
        }else{
            balance = this.balance - b; 
        }
    }

}
class CurrentAccount extends BankAccount{
       int balance;
    void  getbalance(){
        this.balance = balance;
        System.out.println(this.balance);
   }
    void deposit(int a){
        balance = this.balance + a;
    }
    void withdraw(int b){
        balance = this.balance + b;
    }

}
