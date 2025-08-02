import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class BankAccount{
    private double balance;
    public BankAccount(double initialBalance){
        balance=initialBalance;
    }
    public void deposit(double amount){
    if(amount>0){
        balance=balance+amount;
        System.out.println("Amount deposited successfully");
    }else{
        System.out.println("Invalid deposit amount");
    }
}
public void withdraw(double amount){
    if(amount>balance){
        System.out.println("Insufficient Balance");
    }
    else if(amount<=0){
        System.out.println("Invalid withdrawn amount");
    }else{
        balance=balance-amount;
        System.out.println("Withdrawal amount successfully");
    }
}
public double getBalance(){
    return balance;
}
}
public class ATM{
    private BankAccount account;
    private BufferedReader reader;
    public ATM(BankAccount account){
        this.account=account;
        this.reader=new BufferedReader(new InputStreamReader(System.in));
        }
        public void start() throws IOException{
            int choice;
            System.out.println("~~~~Welcome to ATM~~~~");
            do{
                System.out.println("\nChoose an option:-");
                System.out.println("1. Withdraw");
                System.out.println("2. Deposit");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.print("Enter your choice:-");
                choice=Integer.parseInt(reader.readLine());
                switch(choice)
                {
                    case 1:
                        performWithdraw();
                        break;
                    case 2:
                        performDeposit();
                        break;
                    case 3:
                        System.out.println("Your current balance is: "+account.getBalance());
                        break;
                    case 4:
                        System.out.println("Thank you for using the ATM Good bye!");
                        break;
                    default:
                        System.out.println("Invalid choice.Please try again");
                }
            }while(choice!=4);
        }
        private void performWithdraw() throws IOException{
            System.out.print("Enter amount to withdraw:");
            double amount=Double.parseDouble(reader.readLine());
            account.deposit(amount);
        }
        private void performDeposit() throws IOException{
            System.out.print("Enter amount to deposit:");
            double amount=Double.parseDouble(reader.readLine());
            account.deposit(amount);
        }
        public static void main(String[] args) throws IOException{
            BankAccount userAccount=new BankAccount(1000);
            ATM atm=new ATM(userAccount);
            atm.start();
        }
        }