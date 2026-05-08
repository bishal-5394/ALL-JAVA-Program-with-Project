
package basicjava;

import java.util.*;
// import java.util.Arrays;       we can use this also

public class ShortArray2 {

    
    public static void main(String[] args) {
      
        char vowels[] = {'e','u','a','o','i'};
       
     int startIndex = 1;
     int endIndex = 4;
        
        Arrays.sort(vowels,startIndex,endIndex);  // index 1 thke 4 er moddhe shorting korbe order wise.
        
        
       
        System.out.println(Arrays.toString(vowels));
    }
              
     }
