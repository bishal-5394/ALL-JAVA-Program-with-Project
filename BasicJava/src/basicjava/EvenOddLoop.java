
package basicjava;

public class EvenOddLoop {

public static void main(String[] args) {
        
    for(int num = 0; num<=50; ++num)
        {
            if(num==0)
                System.out.println(num+" is Neutral number");
            
            if(num%2==1)
                System.out.println(num+" is Odd number");
            
            else 
                System.out.println(num+" is Even number");
        }
    }
    
}

