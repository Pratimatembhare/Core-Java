import java.util.Scanner;
public class audibleRange {
    	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int x = sc.nextInt();
            // Check if frequency is within the audible range [67, 45000]
            if (x >= 67 && x <= 45000) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
	}
}
