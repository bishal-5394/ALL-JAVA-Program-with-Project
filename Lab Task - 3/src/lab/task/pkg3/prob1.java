
package lab.task.pkg3;

import java.util.*;

public class prob1 {

    
    public static void main(String[] args) {
       
     // create scanner object to read input from user
        Scanner input = new Scanner(System.in);
        
        // ask user to enter the number of elements
        System.out.print("How many numbers you want to insert? ");
        int n = input.nextInt();
        
        // create array of size n
        int[] arr = new int[n];
        
        // ask user to enter the array elements
        System.out.print("Enter the "+n+" array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        
        // sort the array in ascending order using Arrays.sort() method
        Arrays.sort(arr);
        
        // print the sorted array
        System.out.println("Sorted array in ascending order: ");
         
        for (int i = 0; i < n; i++) {
           
            System.out.print(arr[i] + " ");
        }
        System.out.println("\n"); 
    }
}
    

