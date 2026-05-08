package newjava;
import java.util.*;

public class NewJava {
        String name;
        int age;
        double cg;
    public static void main(String[] args) {
        int a,b;
        String c,d;
        Scanner scan = new Scanner(System.in);
        a= scan.nextInt();
        scan.nextLine();   //to clear the input buffer
        c= scan.nextLine();
        b= Integer.parseInt(scan.nextLine());    //scans a line and stores the first int in that line inside the int b
        d= scan.nextLine();
        System.out.println(a+" "+b);
        System.out.println(c+" "+d);
        
    }
    
}
