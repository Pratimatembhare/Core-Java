import java.util.Scanner;
public class checkMultiple{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Number");
        int num = sc.nextInt();
        if(num%3==0 || num%7==0){
            System.out.println("multiple by 3 and 7");
        }else{
            System.out.println("not multiple by 3 and 7");
        }
    }
}