

import java.util.ArrayList;
public class Person {
    
     private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<>();

        // Add information of persons
        persons.add(new Person("Bishal", 22));
        persons.add(new Person("Muntasir", 21));
        persons.add(new Person("Anuvob", 35));

        // Display information of persons
       
        for (Person p : persons)  //using for each loop 
        {
            p.display();
            System.out.println();
        }
    }
}
    

