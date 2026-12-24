import java.util.Scanner;

public class ageing {
    public static void main (String[] args) throws java.lang.Exception
	{
	  Scanner sc = new Scanner(System.in);
	  int T = sc.nextInt();
	  while(T-->0){
	      int X = sc.nextInt();
	      int age = X  - 10;
	      System.out.println(age);
	  }

	}
}
