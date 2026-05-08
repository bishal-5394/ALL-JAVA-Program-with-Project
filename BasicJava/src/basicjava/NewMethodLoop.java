
package basicjava;


public class NewMethodLoop {

   
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int sum = 0;
        
        for( int i : arr)
        {
         sum += i;
          System.out.printf("%d\t",i); //array vitor num gula print korbe
        }
       
        System.out.printf("\nSummation of Array of numbers =  %d\n",sum); //array vitor num gular sum print korbe
    }
    
}
