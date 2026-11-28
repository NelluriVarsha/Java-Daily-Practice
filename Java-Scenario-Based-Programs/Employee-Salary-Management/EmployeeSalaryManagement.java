import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=0;i<n;i++){
            String str=s.next();
            int salary=s.nextInt();
            int bonus=0;
            int rating=s.nextInt();
            if(salary<=0){
                System.out.println("Invalid Salary");
            } else if(rating<1||rating>5){
                System.out.println("Invalid Rating");
            }
            else {
                if(rating==5){
                    bonus=(salary*20)/100;
                } 
                else if(rating==4){
                    bonus=(salary*15)/100;
                }
                else if(rating==3){
                    bonus=(salary*10)/100;
                }
                else if(rating==2){
                    bonus=(salary*5)/100;
                }
                else {
                    bonus=(salary*0)/100;
                }
                System.out.println();
            int finalsalary=bonus+salary;
            System.out.println("Employee Name: "+str);
            System.out.println("Bonus: "+bonus);
            System.out.println("Final Salary: "+finalsalary);
            }
        }
    }
}
