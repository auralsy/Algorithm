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
            int sum = 0;
            
            for(int i = 0; i < 10; i++)
            {
                int num = sc.nextInt();
                sum += num;
            }
            
            double ave = (sum / 10.0);
            long result = Math.round(ave);
            
            System.out.println("#" + n + " " + result);
            n++;
		}
	}
}