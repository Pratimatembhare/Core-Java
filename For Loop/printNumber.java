import java.util.Scanner;
// using for loop to print numbers from 1 to n
public class printNumber {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Numbers");
        int num = sc.nextInt();
        for(int i=1;i<num;i++){
            System.out.println(i);
        }
    }
}
