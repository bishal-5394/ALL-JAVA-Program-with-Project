
package basicjava;

import java.util.Arrays;

public class LargerSmallerArray {

    
    public static void main(String[] args) {
       int num[] = { 0, 1 ,2 ,3, 4, 5};
       
       int CopyOfNum[]= Arrays.copyOf(num,10); // main array er copy make korbe tarpor 10 ghor porjonto default value diye fill korbe
      int CopyOfNum2[]= Arrays.copyOf(num,3); // Array ke 6 ghor theke 3 ghor short krbe
       Arrays.fill(num,0 );  // main array ke zero diye fill korbe.
       
       System.out.println(Arrays.toString(num));
         System.out.println(Arrays.toString(CopyOfNum));
    System.out.println(Arrays.toString(CopyOfNum2));
}
}
