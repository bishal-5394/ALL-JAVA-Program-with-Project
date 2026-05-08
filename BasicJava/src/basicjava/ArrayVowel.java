
package basicjava;

import java.util.*;
// import java.util.Arrays;       we can use this also
public class ArrayVowel {

    
    public static void main(String[] args) {
        // char vowels = new char[5];
        
        char vowels[] = {'a','e','i','o','u'};
       
        // vowels[0]='a';
        // vowels[1]='e';    
        // vowels[2]='i';     we can take this type input also.
        // vowels[3]='o';
        // vowels[4]='u';
        
        vowels[2] = 'x';   // vowel 'i' will replace by x.
       
        
        System.out.println(vowels[3]);
         System.out.println(Arrays.toString(vowels));
        System.out.println("Length of this array of vowels: "+vowels.length); 
        
        
        
    }
    
}
