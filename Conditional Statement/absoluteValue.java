import java.util.Scanner;
public class absoluteValue{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the absolute value");
        int num = sc.nextInt();
        int result = Math.abs(num);
        System.out.println("Absolute Value: " + result);
    }
}