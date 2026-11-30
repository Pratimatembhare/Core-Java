import java.util.Scanner;
public class palindrome{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int num = sc.nextInt();
        int original = num;
        int reverse = (num % 10) * 100
                      +((num/10) % 10) * 10
                      +(num/100);

       if(original==reverse){
        System.out.println("it is palindrome");
       }else{
        System.out.println("it is not palindrome");
       }

    }
}