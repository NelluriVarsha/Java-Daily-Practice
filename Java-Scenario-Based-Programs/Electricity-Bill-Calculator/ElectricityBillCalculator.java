import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String customerName = s.next();
        int units = s.nextInt();
        int bill = 0;
        if (units < 0) {
            System.out.println("Invalid Units");
            return;
        }
        if (units <= 100) {
            bill = units * 2;
        }
        else if (units <= 200) {
            bill = 100 * 2 + (units - 100) * 3;
        }
        else if (units <= 300) {
            bill = 100 * 2 + 100 * 3
                   + (units - 200) * 5;
        }
        else {
            bill = 100 * 2 + 100 * 3 + 100 * 5
                   + (units - 300) * 7;
        }
        System.out.println("Customer Name: " + customerName);
        System.out.println("Electricity Bill: ₹" + bill);
    }
}
