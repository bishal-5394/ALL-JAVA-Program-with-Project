
package ashari;

import java.util.Scanner;

public class GeometryCalculator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Circle calculations
        System.out.print("Enter the radius of the circle: ");
        double circleRadius = scanner.nextDouble();
        
        double circleArea = calculateCircleArea(circleRadius);
        double circleCircumference = calculateCircleCircumference(circleRadius);
        
        System.out.println("Circle Area: " + circleArea);
        System.out.println("Circle Circumference: " + circleCircumference);
        
        // Rectangle calculations
        System.out.print("Enter the length of the rectangle: ");
        double rectangleLength = scanner.nextDouble();
        
        System.out.print("Enter the width of the rectangle: ");
        double rectangleWidth = scanner.nextDouble();
        
        double rectangleArea = calculateRectangleArea(rectangleLength, rectangleWidth);
        double rectanglePerimeter = calculateRectanglePerimeter(rectangleLength, rectangleWidth);
        double rectangleDiagonal = calculateRectangleDiagonal(rectangleLength, rectangleWidth);
        
        System.out.println("Rectangle Area: " + rectangleArea);
        System.out.println("Rectangle Perimeter: " + rectanglePerimeter);
        System.out.println("Rectangle Diagonal Length: " + rectangleDiagonal);
        
        // Sphere calculations
        System.out.print("Enter the radius of the sphere: ");
        double sphereRadius = scanner.nextDouble();
        
        double sphereSurfaceArea = calculateSphereSurfaceArea(sphereRadius);
        
        System.out.println("Sphere Surface Area: " + sphereSurfaceArea);
        
        scanner.close();
    }
    
    public static double calculateCircleArea(double radius) {
        return Math.PI * radius * radius;
    }
    
    public static double calculateCircleCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
    
    public static double calculateRectangleArea(double length, double width) {
        return length * width;
    }
    
    public static double calculateRectanglePerimeter(double length, double width) {
        return 2 * (length + width);
    }
    
    public static double calculateRectangleDiagonal(double length, double width) {
        return Math.sqrt(length * length + width * width);
    }
    
    public static double calculateSphereSurfaceArea(double radius) {
        return 4 * Math.PI * radius * radius;
    }
}

