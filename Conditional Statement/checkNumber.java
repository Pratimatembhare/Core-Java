import java.util.Scanner;
public class checkNumber{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num>0){
            System.out.println("number is possitive");
        }else if(num<0){
            System.out.println("number is negetive");
        }else{
            System.out.println("number is odd");
        }
    }
}