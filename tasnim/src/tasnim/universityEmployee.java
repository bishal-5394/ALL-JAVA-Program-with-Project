
package tasnim;


public class universityEmployee {

   
    public static void main(String[] args) {
        
        Employee employee1 = new Professor(1001, "AB Bishal", 70000, "Computer Science");
        Employee employee2 = new Administrator(2001, "Tasnim Ahnat", 50000,"Admissions");
        Employee employee3 = new SupportStaff(3001, "Tony Kroos", 35000,"Custodian");
// Print employee details
    System.out.println(employee1.toString());
    System.out.println(employee2.toString());
    System.out.println(employee3.toString());
// Calculate total salary
    Employee[] employees = {employee1, employee2, employee3};
    double totalSalary = Employee.totalSalary(employees);
    System.out.println("Total salary: " + totalSalary);
  }
}
    
    

