import java.util.Scanner;
public class rangeNumber{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Number ");
    int num = sc.nextInt();
    if(num>1 && num >100){
        System.out.println("In range");
    }else{
        System.out.println("Out of ranges");
    }
    }
}