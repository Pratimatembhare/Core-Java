import java.util.Scanner;

public class candyStore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int ans;
            if(y<=x){
                ans = y;
            }
            else{
                ans = x + (y-x)*2;
            }
            System.out.println(ans);
        }
    }
}
