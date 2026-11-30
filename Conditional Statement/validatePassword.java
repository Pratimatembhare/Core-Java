import java.util.Scanner;
public class validatePassword{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Input");
        String password = sc.nextLine();
        if(password.length()>8 && password.contains("@")){
            System.out.println("Valid");
        }else{
            System.out.println("Invalid");
        }
    }
}