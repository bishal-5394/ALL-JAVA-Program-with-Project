
package basicjava;


public class MathDemo {

   
    public static void main(String[] args) {
       
        int x = 20, a =2;
        int y = -10, b = 5;
        
        int max = Math.max(x, y);
        int min = Math.min(x, y);
        int absolute = Math.abs(y);
        double power = Math.pow(a, b);
        
        System.out.println("Maximum = "+max);
        System.out.println("Minimum = "+min);
        System.out.println("Absolute value of Y = "+absolute);
        System.out.println("a to the Power b = "+power);
        
        int round = Math.round(8.756f);
        
        System.out.println("Round value of 8.756 is = "+round); 
        // 8.5 er niche hole 8 print krbe 8.5 er upor hole 9 print krbe
        
        double ValueOfpi = (Math.PI);
        
        System.out.println("Value of PI is = "+ ValueOfpi);

    }
    
}
