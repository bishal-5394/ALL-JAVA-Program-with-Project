import java.util.Scanner;
public class Prob3 {

   
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

String str1 = input.nextLine();
String str2 = input.nextLine();

String str1Lower = str1.toLowerCase();
String str2Lower = str2.toLowerCase();

System.out.println("Lower Case:");
System.out.println("" + str1Lower);
System.out.println("" + str2Lower);

String str1Upper = str1.toUpperCase();
String str2Upper = str2.toUpperCase();

System.out.println("Upper Case:");
System.out.println("" + str1Upper);
System.out.println("" + str2Upper);
}}
    

