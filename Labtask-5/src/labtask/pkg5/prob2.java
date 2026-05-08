
package labtask.pkg5;
import java.util.Scanner;

public class prob2 {

public static int max(int x, int y) {
if (x > y) {
return x;
} 
else {
return y;
}}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
System.out.println("Enter First Number: ");
int num1 = sc.nextInt();
System.out.println("Enter Second Number: ");
int num2 = sc.nextInt();
System.out.println("Maximum value is= " + max(num1, num2));
        
    }
    
}
