
package labtask.pkg5;

import java.util.Scanner;

public class prob1 {
    public double addition(double x, double y) {
double res = x + y;
return res;
}
public double subtraction(double x, double y) {
if (x > y) {
return x - y;
} else {
return y - x;
}
}
public double multiplication(double x, double y) {
return x * y;
}
public double division(double x, double y) {
if (y == 0) {
System.out.println("Error!");
return 0;
}
else {
return x / y;}
}

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.println("Enter First Number: ");
double num1 = sc.nextDouble();

System.out.println("Enter Second Number: ");
double num2 = sc.nextDouble();

prob1 obj = new prob1();

System.out.println("Addition= " + obj.addition(num1, num2));
System.out.println("Subtraction= " + obj.subtraction(num1, num2));
System.out.println("Multiplication= " + obj.multiplication(num1, num2));
System.out.println("Division= " + obj.division(num1, num2));
 }}
    
