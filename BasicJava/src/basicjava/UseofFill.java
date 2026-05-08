
package basicjava;

import java.util.*;

public class UseofFill {

    
    public static void main(String[] args) {
       char vowels[]={'e','a','o','i','u'};
       
       Arrays.fill(vowels,'x'); // all vowel replace by x.
       
       System.out.println(Arrays.toString(vowels));
    }
    
}
