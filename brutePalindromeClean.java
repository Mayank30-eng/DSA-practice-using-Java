import java.util.*;
import java.lang.*;
import java.io.*;

class brutePalindromeClean
{
    static boolean palin(String s){
        StringBuilder clean = new StringBuilder();
        for ( char ch : s.toCharArray() ) {
            
            if (ch>='A'&&ch<='Z'){
                clean.append((char)(ch+32));
                
            } 
            else if(ch>='a' && ch<='z'){
                clean.append(ch);
            }
            else if (ch >= '0' && ch <= '9') {
                clean.append(ch);
            }
            
        }
        
        // reverse string 
        StringBuilder rev = new StringBuilder();
        for (int i = clean.length() - 1; i >= 0; i--) {
            rev.append(clean.charAt(i));
        }
         // Step 3: Compare both strings
        return clean.toString().equals(rev.toString());
        
        
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		String s = "A191j";
		System.out.println(palin(s));
		

	}
}
