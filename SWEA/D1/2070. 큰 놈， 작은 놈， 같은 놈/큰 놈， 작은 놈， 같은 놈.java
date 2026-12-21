import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();
        int n = 1;

		for(int test_case = 1; test_case <= T; test_case++)
		{
            int a = sc.nextInt();
            int b = sc.nextInt();
            
            if(a > b)
            {
                System.out.println("#" + n + " " + ">");
            }
            else if(a < b)
            {
                System.out.println("#" + n + " " + "<");
            }
            else
            {
                System.out.println("#" + n + " " + "=");
            }
            
            n++;
		}
	}
}