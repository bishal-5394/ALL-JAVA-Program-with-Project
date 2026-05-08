package basicjava;

import java.util.*;

public class RelationalOperator {

    
public static void main(String[] args) {
        
    int num1, num2;
        
    System.out.println("Enter Two Number : ");
        
    Scanner scan = new Scanner(System.in);
        
    num1 = scan.nextInt();
        
    num2 = scan.nextInt();
        
//is equal to
        System.out.println(num1 == num2);
//is not equal to
        System.out.println(num1!= num2);
//is greater than        
        System.out.println(num1 > num2);
//is less than
        System.out.println(num1 < num2);
//is greater than or equal
        System.out.println(num1 >= num2);
//is less than or equal
        System.out.println(num1 <= num2);
    }
    
}
