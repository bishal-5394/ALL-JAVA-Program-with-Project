
package labtask.pkg2;

import java.util.*;

public class prob7 {

    public static void main(String[] args) {
       
    int n; char s;
       
       Scanner scan = new Scanner(System.in);
       
        System.out.println("Test Case = ");
       
        n = scan.nextInt();
       
    for(int i =0; i<n; i++)
    {
        s = scan.next().charAt(0);
        
        
        
        if ((s>='A' && s<='Z')|| (s>='a' && s<='z'))
            
        {
           if((s=='a'||s=='e'||s=='i'||s=='o'||s=='u') ||(s=='A'||s=='E'||s=='I'||s=='O'||s=='U') )
               
               System.out.printf("%c is an Alphabet : It is an Vowel\n", s);
           else
               System.out.printf("%c is an Alphabet : It is an Consonant\n", s);
               
        }
       else if(s>='0' && s<='9')
            
             System.out.printf("%c is a Digit\n",s);
        
        else
             System.out.printf("%c is a special character\n", s);
        
        }
        
    }
    
}
