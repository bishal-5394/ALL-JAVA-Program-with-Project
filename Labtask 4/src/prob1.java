import java.util.Scanner;
public class prob1 {

  
public static void main(String[] args) {
        
Scanner sc = new Scanner(System.in);

String st1;
String st2;
String st3;
String space = " ";

System.out.print("String - 1:");
st1 = sc.next();
System.out.print("String - 2:");
st2 = sc.next();
System.out.print("String - 3:");
st3 = sc.next();

String res = st1 + space + st2 + space + st3;
System.out.println("" + res);
     
    }
}
