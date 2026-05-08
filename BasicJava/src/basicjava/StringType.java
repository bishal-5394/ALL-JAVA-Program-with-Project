
package basicjava;


public class StringType {

    
    public static void main(String[] args) {
      String check = " ";
      String name = "Bishal Biswas"; //space soho 13 character
      String country = "Bangladesh"; 
        
      String   literalString1 = "abc"; //here "String" is reserve keyword like int, double, char etc.
      String   literalString2 = "abc"; // String keyword er S always Uppercase hobe.
      
      String objectString1 = new String("xyz");
      String objectString2 = new String("xyz");
      String letter1 = "i love u"; //lowercase
      String letter2 = "I LOVE U"; //uppercase
      String line = "The cow fly in the sky";
      
System.out.println(literalString1 == literalString2); //true value print korbe

System.out.println(objectString1 == objectString2); //False cz two object never be same

System.out.println(name.length()); //for find name string length which is integer

System.out.println(name.isEmpty()); //name string is empty or not. ans will false.

System.out.println(check.isEmpty()); // ans will true cz check string is empty

System.out.println(name.toUpperCase()); // all word in name will be uppercase

System.out.println(name.toLowerCase()); //All word in name will be lowercase

System.out.println(name.equals(country)); //string compare, ans will be false.

System.out.println(letter1.equalsIgnoreCase(letter2)); // it will ignore uppercase & lowercase

System.out.println(line.replace("cow", "Birds")); // cow word replaced by Birds.

System.out.println(line.contains("sky")); //line namok variable er datay "sky" ase naki check korbe.
    }
    
}
