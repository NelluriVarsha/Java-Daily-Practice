import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        if (n <= 0) {
            System.out.println("Invalid Number Of Products");
            return;
        }
        int[] a = new int[n];
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
            hm.put(a[i], hm.getOrDefault(a[i], 0) + 1);
        }
        int maxFreq = 0;
        int mostFreqId = 0;
        for (int id : hm.keySet()) {
            int freq = hm.get(id);
            if (freq > maxFreq) {
                maxFreq = freq;
                mostFreqId = id;
            }
        }
        System.out.println("Product Frequencies:");
        for (int id : hm.keySet()) {
            System.out.println(id + " - " + hm.get(id));
        }
        System.out.println("Total Products: " + n);
        System.out.println("Most Frequent Product ID: " + mostFreqId);
        System.out.println("Frequency: " + maxFreq);
    }
}
