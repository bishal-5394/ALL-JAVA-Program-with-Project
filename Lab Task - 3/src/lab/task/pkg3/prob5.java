
package lab.task.pkg3;

import java.util.Scanner;

public class prob5 {

  
public static void main(String[] args) {
     
Scanner scan = new Scanner(System.in);

System.out.println("Enter the Numbers: ");

int num1 = scan.nextInt();
int num2 = scan.nextInt();
int num3 = scan.nextInt();

int temp1 = Math.max(num1, num2);

  temp1 = Math.max(temp1, num3);

int temp2 = Math.min(num1, num2);

  temp2 = Math.min(temp2, num3);

   System.out.println("Maximum Value: "+temp1);
   System.out.println("Minimum Value: "+temp2);
  }
}
