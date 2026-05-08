import java.util.Scanner;
public class Studentcls {
    
private String name;
private int id;
private double cgpa;

public void insertRecord(String name, int id, double cgpa) {
this.name = name;
this.id = id;
this.cgpa = cgpa;}

public void displayRecord() {
System.out.println("Name: " + name);
System.out.println("ID: " + id);
System.out.println("CGPA: " + cgpa);
}
public static void main(String[] args) {
    
Scanner sc = new Scanner(System.in);

Studentcls s1 = new Studentcls();
System.out.println("Enter 1st Student details:");
System.out.print("Enter student name: ");
String name1 = sc.nextLine();
System.out.print("Enter student ID: ");
int id1 = sc.nextInt();
System.out.print("Enter student CGPA: ");
double cgpa1 = sc.nextDouble();

s1.insertRecord(name1, id1, cgpa1);

Studentcls s2 = new Studentcls();

System.out.println("Enter 2nd Student details:");
System.out.print("Enter student name: ");

sc.nextLine();

String name2 = sc.nextLine();
System.out.print("Enter student ID: ");
int id2 = sc.nextInt();
System.out.print("Enter student CGPA: ");
double cgpa2 = sc.nextDouble();

s2.insertRecord(name2, id2, cgpa2);

System.out.print(" \n ");

System.out.println("Record of Student 1:");

s1.displayRecord();

System.out.print(" \n ");

System.out.println("Record of Student 2:");

s2.displayRecord();
    }
    
}
