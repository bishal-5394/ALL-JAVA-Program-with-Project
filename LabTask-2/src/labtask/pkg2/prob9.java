
package labtask.pkg2;

  public class prob9 {

    public static void main(String[] args) {
        
        int i;
        
        for ( i=1; i<100; i++)
        {
            if(i==30 || i ==60 || i==90)
              
            continue;
          
	    if (i%3==0 && i%6==0) 
            
            System.out.printf("%d  ",i);			
        }
        
	System.out.println("\n");
    }
}
