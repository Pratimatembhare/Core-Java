import java.util.Scanner;

public class savingTaxes {
    public static void main (String[] args) throws java.lang.Exception
	{
	 Scanner sc = new Scanner(System.in);
	 int T = sc.nextInt();
	 while(T-->0){
	     int x = sc.nextInt();
	     int y = sc.nextInt();
	     int result = x-y;
	     System.out.println(result);
	 }

	}
}
