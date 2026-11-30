import java.util.Scanner;
public class checkLeap{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the year");
        int year = sc.nextInt();
        if(year%4==0){
            System.out.println("devide by 4 it is call leap year");
        }else{
            System.out.println("not a leap year");
        }
    }
}