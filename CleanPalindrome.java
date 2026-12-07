import java.util.*;
import java.lang.*;
import java.io.*;

class CleanPalindrome
{
    static boolean palin(String s){
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left ++;
                continue;
            }
            if (!Character.isLetterOrDigit(s.charAt(right))) {
                right --;
                continue;
            }
            if(Character.toLowerCase(s.charAt(left)) !=Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right --;
        
          
            
        }
        return true;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		String s = "A191a";
		
		System.out.println(palin(s));

	}
}
