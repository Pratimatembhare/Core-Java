import java.util.Scanner;

public class chefChoacolates {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = sc.nextInt();
            int totalChocolates= (x*5) + (y*10);
            int ans = totalChocolates/z;
             
            System.out.println(ans);
        }
    }
}
