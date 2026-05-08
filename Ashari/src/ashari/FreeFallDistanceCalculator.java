
package ashari;

import java.util.Scanner;

public class FreeFallDistanceCalculator {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        final double GRAVITY = 9.81; // Earth's gravity in m/s^2
        
        System.out.print("Enter the time in seconds: ");
        double time = scanner.nextDouble();
        
        double distance = calculateFreeFallDistance(GRAVITY, time);
        
        System.out.println("The object will fall approximately " + distance + " meters.");
        
        scanner.close();
    }
    
    public static double calculateFreeFallDistance(double gravity, double time) {
        // The formula for distance in free fall: d = 0.5 * g * t^2
        return 0.5 * gravity * time * time;
    }
}

