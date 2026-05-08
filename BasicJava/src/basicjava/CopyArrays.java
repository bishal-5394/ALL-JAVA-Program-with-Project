
package basicjava;

import java.util.Arrays;

public class CopyArrays {

  
    public static void main(String[] args) {
       int num[] = { 0, 1 ,2 ,3, 4, 5};
       
       int CopyOfNum[]= Arrays.copyOf(num,num.length); // main array er copy make korbe
       
       Arrays.fill(num,0 );  // main array ke zero diye fill korbe.
       
       System.out.println(Arrays.toString(num));
         System.out.println(Arrays.toString(CopyOfNum));
    
}
}
