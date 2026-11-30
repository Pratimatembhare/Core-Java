import java.util.Scanner;
public class threeGreatest{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a>=b && a>=c){
            System.out.println("Greatest Number a");
        }else if(b>=a && b>=c){
            System.out.println("Greatest Number b");
        }else{
            System.out.println("Greatest Number c");
        }

    }
}