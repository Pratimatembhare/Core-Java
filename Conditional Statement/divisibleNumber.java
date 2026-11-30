import java.util.Scanner;
public class divisibleNumber{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        if(num %5 ==0 && num % 11==0){
            System.out.println("divide by 5 and 11");
        }else{
            System.out.println("not divide by 5 and 11");
        }
    }
}