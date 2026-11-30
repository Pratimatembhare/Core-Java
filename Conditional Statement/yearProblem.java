import java.util.Scanner;
public class yearProblem{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the input");
        int num = sc.nextInt();
        if(num%100==0){
            System.out.println("Century year");
        }else{
            System.out.println("not a Century Year");
        }
    }
}