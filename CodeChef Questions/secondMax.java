import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	  Scanner sc = new Scanner(System.in);
	  int N = sc.nextInt();
	  while(N-->0){
	      int a = sc.nextInt();
	      int b = sc.nextInt();
	      int c = sc.nextInt();
	      int ans;
	      
	      if (a > b && a > c) {
                ans = Math.max(b, c);
            }
            else if (b > a && b > c) {
                ans = Math.max(a, c);
            }
            else {
                ans = Math.max(a, b);
            }
            System.out.println(ans);
	      }

	}
}
