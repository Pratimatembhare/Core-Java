import java.util.Scanner;
public class threeDigitEven{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        if(num<100 || num > 999){
           System.out.println("valid  3 digit - number ");
        }else if(num %2 !=0){
            System.out.println("Not Even");
        }else{
            System.out.println("not a 3 digit number");
        }
    }
}