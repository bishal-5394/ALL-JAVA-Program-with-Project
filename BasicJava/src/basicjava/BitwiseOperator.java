
package basicjava;


public class BitwiseOperator {

   
    public static void main(String[] args) {
        
       int a = 15;
       int b = 30;
       int BitAnd,BitOr,BitExor,RightShift,LeftShift;
       
       BitAnd = a & b;
       BitOr = a | b;  // Binary te niye and or exor opertn kore result decimal dbe
       BitExor = a ^ b;
       
        System.out.println("a & b = "+BitAnd);
         System.out.println("a | b = "+BitOr);
          System.out.println("a ^ b = "+BitExor);
          
       RightShift = a >> 3; // a er value ke 2 diye 3 ber divide korbe   
       LeftShift = b << 5; // b er value ke 2 diye 5 ber gun korbe   
       
        System.out.println("a >> 3 = "+RightShift);
        
        System.out.println("b << 5 = "+LeftShift);
    }
    
}
