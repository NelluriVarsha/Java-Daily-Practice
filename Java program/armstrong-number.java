import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int org=n;
        int sum=0;
        int count=0;
        int temp=n;
        while(temp>0){
            count++;
            temp/=10;
        }
        while(n>0){
            int ld=n%10;
            int p=1;
            for(int i=0;i<count;i++){
                p*=ld;
            }
            sum+=p;
            n/=10;
        }
        System.out.print(sum==org ? "Armstrong Number" : "Not an Armstrong Number");
    }
}
