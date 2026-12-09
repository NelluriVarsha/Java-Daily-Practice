import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        } 
        int[] res=new int[n];
        int prefix=1, suffix=1;
        for(int i=0;i<n;i++){
            res[i]=prefix;
            prefix*=a[i];
        }
        for(int i=n-1;i>=0;i--)
        {
            res[i]*=suffix;
              suffix*=a[i];  
        }
        System.out.println(Arrays.toString(res));
    }
}
