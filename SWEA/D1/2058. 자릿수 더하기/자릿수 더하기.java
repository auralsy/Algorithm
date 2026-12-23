import java.util.*;
import java.io.*;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);

        int sum = 0;
        String str = sc.next();
            
        int len = str.length();
            
        for(int i = 0; i < len; i++)
        {
            sum += Character.getNumericValue(str.charAt(i));
        }
            
        System.out.println(sum);
	}
}