
package questionuml;


public class Test {

    
    public static void main(String[] args) {
        
        Ball b1 = new Ball("Ball Brand");
        
        BaseBall b = new BaseBall("nike");
        
        FootBall f = new FootBall("adiddas");
        
        b.bounce();
        b.toss();
        
        System.out.println(b1.getBrandName()); 
            System.out.println(b.getBrandName()); 
                System.out.println(f.getBrandName()); 
        
        f.bounce();
        f.toss();
        
        
    }
    
}
