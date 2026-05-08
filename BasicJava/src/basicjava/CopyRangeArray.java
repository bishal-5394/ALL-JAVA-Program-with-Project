
package basicjava;

import java.util.Arrays;

public class CopyRangeArray{
    
public static void main(String[] args) {
       int num[] = { 0, 1 ,2 ,3, 4, 5};
       
       int StartIndex = 1;
       int EndIndex = 4;
       
       int StartIndex2 = 2;
       int EndIndex2 = 15;
       
       int StartIndex3 = 0;
       int EndIndex3 = 3;
       
       int CopyOfNum[]= Arrays.copyOfRange(num,StartIndex,EndIndex); // main array er copy make korbe range er vitor
 
       int CopyOfNum2[]= Arrays.copyOfRange(num,StartIndex2,EndIndex2); // main array copy make kore 15 ghor large korbe
      
       int CopyOfNum3[]= Arrays.copyOfRange(num,StartIndex3,EndIndex3); // main array copy kore 3 ghor porjonto short korbe
       
       System.out.println("Main Number array: "+Arrays.toString(num));
       System.out.println("Copy of Range: "+Arrays.toString(CopyOfNum));
       System.out.println("Copy of Increase Range: "+Arrays.toString(CopyOfNum2));
       System.out.println("Copy of Decrease Range: "+Arrays.toString(CopyOfNum3));

}
}