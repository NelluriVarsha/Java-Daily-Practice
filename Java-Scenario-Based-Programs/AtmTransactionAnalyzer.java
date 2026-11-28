import java.util.Scanner;
public class AtmTransactionAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long balance = sc.nextLong();
        int count = 0;
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String transactionType = sc.next();
            long amount = sc.nextLong
            if (amount <= 0) {
                System.out.println("Invalid Amount");
            }
            else if (transactionType.equalsIgnoreCase("DEPOSIT")) {
                balance += amount;
                count++;
                System.out.println("Deposit Successful");
            }
            else if (transactionType.equalsIgnoreCase("WITHDRAW")) {
                if (balance >= amount) {
                    balance -= amount;
                    count++;
                    System.out.println("Withdrawal Successful");
                }
                else {
                    System.out.println("Insufficient Balance");
                }
            }
            else {
                System.out.println("Invalid Transaction");
            }
        }
        System.out.println("Final Balance: " + balance);
        System.out.println("Successful Transactions: " + count);
    }
}
