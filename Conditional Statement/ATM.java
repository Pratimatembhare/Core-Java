import java.util.Scanner;
public class ATM{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int currectPin = 1234;
        int balance = 5000;
        System.out.println("Enter your PIN");
        int pin = sc.nextInt();
        if(pin == currectPin){
            System.out.println("Enter the withdrawal amount");
            int amount = sc.nextInt();
            if(amount >0 && amount <= balance){
                balance = balance - amount;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining balance: " + balance);
            }else{
                System.out.println("Insufficient Balance or Invalid Amount");
            }
        }

    }
}