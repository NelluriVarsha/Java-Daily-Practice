import java.util.*;
class MaximumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        }
        int k=s.nextInt();
        int windowSum=0;
        for(int i=0;i<k;i++){
            windowSum+=a[i];
        }
        int maxSum=windowSum;
        for(int i=k;i<n;i++){
            windowSum=windowSum-a[i-k]+a[i];
            maxSum=Math.max(maxSum, windowSum);
        }
        System.out.println(maxSum);
    }
}
