
package lab.task.pkg3;

import java.util.*;

public class prob8 {

    
public static void main(String[] args) {
    Scanner radius = new Scanner(System.in);

     System.out.print("Enter the Radius of the circle: ");

        double Radius = radius.nextDouble();

        double area = Math.PI * Math.pow(Radius, 2);

     System.out.println("Area of the Circle: "+area);
    }
}
