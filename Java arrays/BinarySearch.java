import java.util.*;
class Main{
static int binarySearch(int[] a,int k){
        int l=0, r=a.length-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(a[mid]==k){
                return mid;
            } else if(a[mid]<k){
                l=mid+1;
            }
            else {
                r=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        }
        int k=s.nextInt();
        int res=binarySearch(a,k);
        if(res!=-1) System.out.println(res);
        else System.out.print("Element not found");
    }
}
