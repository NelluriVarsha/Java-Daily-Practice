import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if (n <= 0) {
            System.out.println("Invalid Number Of Transactions");
            return;
        }
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        }
        long balance=s.nextLong();
        long depositAmount=0, withdrawAmount=0;
        int d=0,w=0;
        for(int i=0;i<n;i++){
            if(a[i]>0){
                balance+=a[i];
                depositAmount+=a[i];
                d++;
            } else if(a[i]<0){
                if(balance>=-(long)a[i]){
                    balance+=a[i];
                    withdrawAmount += -(long) a[i];
                    w++;
                } else {
                    System.out.println("Insufficient Balance");
                }
            } else {
                System.out.println("No Transaction");
            }
        }
        System.out.println();
        System.out.println("Total Deposits: "+depositAmount);
        System.out.println("Total Withdrawals: "+withdrawAmount);
        System.out.println("Final Balance: "+balance);
        System.out.println("Number of Deposits: "+d);
        System.out.println("Number of Withdrawals: "+w);
    }
}
