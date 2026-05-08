
package oopbyanisul;


public class Test {
    
    public static void main(String[] args) {
        
       Teacher tutor1; //1st obj decleare
       
tutor1 = new Teacher(); // create obj1
       
      /*  tutor1.name = "Bishal Biswas";
          tutor1.gender = "Male";
          tutor1.phone = 1761896783;  */
      
tutor1.setInformation("AB Bishal","Male", 1761896783);  //peramiter passing
      
    /* System.out.println("Name: "+tutor1.name );
       System.out.println("Gender: "+tutor1.gender );
       System.out.println("Phone: "+tutor1.phone );  */
    
tutor1.displayInformation();   // method call for print tutor1 info
    
    System.out.println(); //for new line
    
      
Teacher tutor2 = new Teacher(); // create obj2 with decleare
       
tutor2.setInformation("Anamika Sarker","Female", 1533404960);  //peramiter passing
      
    /*  tutor2.name = "Anamika Sarker";
      tutor2.gender = "Female";
      tutor2.phone = 1731896700;  */
      
      
tutor2.displayInformation(); // method call for print tutor2 info
      
   
      /* System.out.println("Name: "+tutor2.name );
         System.out.println("Gender: "+tutor2.gender );
         System.out.println("Phone: "+tutor2.phone ); */
 
    }
    
}
