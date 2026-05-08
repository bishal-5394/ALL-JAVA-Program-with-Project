
package lab.task.pkg3;

import java.util.Scanner;

public class prob2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, search,j, i,x;
        boolean found = false;
        
        System.out.print("Total Case = ");
        x = input.nextInt();

      
        // input the number of elements
        System.out.print("How many numbers you want to insert? ");
        n = input.nextInt();

        // input the array
        int[] arr = new int[n];
        System.out.print("Enter " + n + " array elements: ");
        for (i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        
     
        for(j=1; j<=x;j++){
            System.out.println("Case:" +j);
        // search for the element
        System.out.print("Enter data you want to search: ");
        search = input.nextInt();
        for (i = 0; i < n; i++) {
            if (arr[i] == search) {
                System.out.println(search + " found at index " + i);
                found = true;
                break;
             }
            else
              System.out.println(search + " not found in the array");
            break;
          }
            /*if (!found) 
            System.out.println(search + " not found in the array"); */
           
        }
       }
}
     
   



