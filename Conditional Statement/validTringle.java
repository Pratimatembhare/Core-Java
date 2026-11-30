import java.util.Scanner;
public class validTringle{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Tringle");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a+b>c && a+c>b && b+c >a){
            System.out.println("Valid Tringle");
        }else{
            System.out.println("Not Valid Tringle");
        }
    }
}