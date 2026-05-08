import java.util.Scanner;
public class prob2 {

    
public static void main(String[] args) {
    
Scanner scanner = new Scanner(System.in);

System.out.print("String - 1:");
String str1 = scanner.nextLine();
System.out.print("String - 2:");
String str2 = scanner.nextLine();
System.out.print("String - 3:");
String str3 = scanner.nextLine();

if (str1.equals(str2) && !str1.equals(str3)) 

{System.out.println("String - 1 is Equals to String- 2.");}
 
else if (str1.equals(str3) && !str1.equals(str2)) 

{System.out.println("String - 1 is Equals to String- 3.");}
 
else if (str2.equals(str3) && !str2.equals(str1)) 
    
{System.out.println("String 2 is Equals to String- 3.");}

else if (str1.equals(str2) && str1.equals(str3))

{System.out.println("All three strings are equal.");}

else {System.out.println("No two strings are equal.");}
  }
}
