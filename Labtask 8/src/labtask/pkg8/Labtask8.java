
package labtask.pkg8;

import java.util.ArrayList;

public class Labtask8 {

    
    
    public static void main(String[] args) {
        // Create an ArrayList of Integer
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add elements to the ArrayList
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // Display the ArrayList
        System.out.println("ArrayList: " + numbers);

        // Get an element at a specific index
        int element = numbers.get(2);
        System.out.println("Element at index 2: " + element);

        // Set an element at a specific index
        numbers.set(3, 45);
        System.out.println("ArrayList after setting element at index 3: " + numbers);

        // Remove an element at a specific index
       numbers.remove(1);
        System.out.println("ArrayList after removing element at index 1: " + numbers);

        // Clear all elements from the ArrayList
        numbers.clear();
        System.out.println("ArrayList after clearing all elements: " + numbers);

        // Get the size of the ArrayList
        int size = numbers.size();
        System.out.println("Size of the ArrayList: " + size);
    }
}

    
    

