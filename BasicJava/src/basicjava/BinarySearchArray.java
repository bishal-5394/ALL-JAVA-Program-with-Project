
package basicjava;

import java.util.*;
// import java.util.Arrays;       we can use this also

public class BinarySearchArray {

    
    public static void main(String[] args) {
      
        char vowels[] = {'e','a','o','i','u'};
       
        
        Arrays.sort(vowels);  // choto theke boro akare sajabe(ekei shorting bole)
        
    char key = 'o'; // short korar por search korbe
    
int foundItemIndex = Arrays.binarySearch(vowels,key); // binary search e int value return hoy    
       // key te rakha vowel er index num search hobe
       
         
       
       int startIndex = 1;
       int endIndex =3;
       
       char key2 ='i';
       
       int foundItemIndex2 = Arrays.binarySearch(vowels,startIndex,endIndex,key2);
       
       
        System.out.println(Arrays.toString(vowels));
        
        System.out.println("Index of 'o' vowels: "+foundItemIndex);
        
         
        
         System.out.println("Index of 'i' vowels: "+foundItemIndex2);
        
              
     }
    
}
