import java.util.*;
public class StudentAttendanceManagement {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if(n<=0){
            System.out.println("Invalid Number Of Student");
        } else {
            int present=0, absent=0;
            for(int i=0;i<n;i++){
                char ch=s.next().charAt(0);
                if(ch=='P'||ch=='p'){
                    present++;
                } else if(ch=='A'||ch=='a') {
                    absent++;
                } else {
                    System.out.println("Invalid Status");
                }
            }
            int validStudents = present + absent;
            double percentage = validStudents == 0 ? 0 :(present / (double) validStudents) * 100;
        System.out.println();
        System.out.println("Total Students: "+n);
        System.out.println("Present: "+present);
        System.out.println("Absent: "+absent);
        System.out.printf("Attendance Percentage: %.2f%%%n", percentage);
        }
    }
}
