import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
        
        long n = 1;
        int t = sc.nextInt();
        
        System.out.print(n + " ");
        
        for(int i = 1; i <= t; i++){
            n = n*2;
            
            System.out.print(n + " ");
        }
        
	}
}