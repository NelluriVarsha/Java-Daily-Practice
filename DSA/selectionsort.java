import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        }
        for(int i=0;i<n-1;i++){
            int minidx=i;
            for(int j=i+1;j<n;j++){
                if(a[j]<a[minidx]){
                    minidx=j;
                }  
            }
            int temp=a[i];
            a[i]=a[minidx];
            a[minidx]=temp;
        }
        System.out.println(Arrays.toString(a));
    }
}
