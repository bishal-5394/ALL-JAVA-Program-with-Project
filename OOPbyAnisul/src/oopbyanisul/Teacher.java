
package oopbyanisul;


public class Teacher {
    
    String name,gender;
    
    int phone;
  
  void setInformation(String n,String G,int p) //create method for flexible input
  {
      
        name = n;
        gender = G;
        phone = p;
      
  }
  
  void displayInformation()  //create method for flexible output
   {
      
      System.out.println("Name: "+name );
      System.out.println("Gender: "+gender );
      System.out.println("Phone: "+phone );   
      
   }
    
}
