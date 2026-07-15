import java.util.Scanner;

public class Bankaccountdemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bankaccount account = new Bankaccount();
        System.out.println("Enter the account number:");
        account.accountNumber = sc.nextInt();
        
        System.out.println("Enter the Intial amount:");
        account.balance = sc.nextDouble();
        System.out.println("Enter Deposit amount:");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);
        System.out.println("Enter Withdraw amount:");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);
        account.CheckBalance();
        sc.close();

            }

}
