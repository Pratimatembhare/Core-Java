import java.util.Scanner;
public class citizen{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age");
        int age = sc.nextInt();
        if(age>60){
            System.out.println("Senior citizen");
        }else{
            System.out.println("Not a senior citizen");
        }
    }
}