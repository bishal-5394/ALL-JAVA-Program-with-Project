
package lab.task.pkg3;

import java.util.*;

public class prob7 {

 public static void main(String[] args) {
     
     Random number = new Random();
     
        int randomNumber1 = number.nextInt(200);
        int randomNumber2 = number.nextInt(200);
        int randomNumber3 = number.nextInt(200);
        int randomNumber4 = number.nextInt(200);
        int randomNumber5 = number.nextInt(200);
        
        System.out.println("1st Random Number : " + randomNumber1);
        System.out.println("2nd Random Number : " + randomNumber2);
        System.out.println("3rd Random Number : " + randomNumber3);
        System.out.println("4th Random Number : " + randomNumber4);
        System.out.println("5th Random Number : " + randomNumber5);
    }
    
}
