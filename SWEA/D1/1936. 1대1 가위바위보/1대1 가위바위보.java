import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
        
        int A = sc.nextInt();
        int B = sc.nextInt();
        
        if(A > B)
        {
            if(A == 3 && B == 1)
                System.out.println("B");
            else
            	System.out.println("A");
        }
        else
            System.out.println("B");
	}
}