import java.util.*;
class Main {
    static int findMin(int a[]) {
        int min = a[0];
        for(int i = 0; i < a.length; i++) {
            if(a[i] < min) {
                min = a[i];
            }
        }
        return min;
    }
    static int findMax(int a[]) {
        int max = a[0];
        for(int i = 0; i < a.length; i++) {
            if(a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }
    static int countCritical(int a[]) {
        int count = 0;
        for(int i = 0; i < a.length; i++) {
            if(a[i] < 20) {
                count++;
            }
        }
        return count;
    }
    static int countNormal(int a[]) {
        int count = 0;
        for(int i = 0; i < a.length; i++) {
            if(a[i] >= 20 && a[i] <= 80) {
                count++;
            }
        }
        return count;
    }
    static ArrayList<Integer> extractCritical(int a[]) {
        ArrayList<Integer> result = new ArrayList<>();

        for(int i = 0; i < a.length; i++) {
            if(a[i] < 20) {
                result.add(a[i]);
            }
        }
        return result;
    }
    static int countCharging(int a[]) {
        int count = 0;
        for(int i = 1; i < a.length; i++) {
            if(a[i] > a[i-1]) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        if(n < 1 || n > 10) {
            System.out.println("Invalid number of readings");
            return;
        }
        int a[] = new int[n];
        for(int i = 0; i < n; i++) {
            a[i] = s.nextInt();

            if(a[i] < 0 || a[i] > 100) {
                System.out.println("Invalid SOC. Values must be from 0 to 100.");
                return;
            }
        }
        System.out.println("Lowest value: " + findMin(a));
        System.out.println("Highest value: " + findMax(a));
        System.out.println("Critical count: " + countCritical(a));
        System.out.println("Normal count: " + countNormal(a));
        System.out.println("Critical values: " + extractCritical(a));
        System.out.println("Charging count: " + countCharging(a));
    }
}
