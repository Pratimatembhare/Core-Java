import java.util.Scanner;
public class upperToLower{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Case");
        char ch = sc.nextLine().charAt(0);
        if(ch >'A' && ch<'B'){
            System.out.println("Uppercase laters ");
        }else if(ch > 'a' && ch<'b'){
            System.out.println("Lowercase laters");
        }
    }
}