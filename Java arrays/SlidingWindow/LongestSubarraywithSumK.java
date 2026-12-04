import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }
        int k = s.nextInt();
        int left = 0;
        int currentSum = 0;
        int maxLength = 0;

        for (int right = 0; right < n; right++) {
            currentSum+=a[right];
            while(currentSum>k){
                currentSum-=a[left];
                left++;
            }
            if(currentSum==k){
                int curLen=right-left+1;
                maxLength=Math.max(curLen, maxLength);
            }
        }

        System.out.println(maxLength);
    }
}
