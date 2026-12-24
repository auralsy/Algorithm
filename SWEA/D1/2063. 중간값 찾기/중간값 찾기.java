import java.util.*;
import java.io.*;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();
        
        int[] arr = new int[T];
        int n = 0;
        
		for(int test_case = 1; test_case <= T; test_case++)
		{
            arr[n] = sc.nextInt();
            n++;
		}
        
        Arrays.sort(arr);
        
        System.out.println(arr[n/2]);
	}
}