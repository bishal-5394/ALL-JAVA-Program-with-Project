package game;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
public class Minesweeper {
    
    JFrame frame;
    JPanel textPanel;
    JPanel buttonPanel;
    JButton buttons[][];
    int solution[][];
    JButton resetButton;
    JButton flag;
    JLabel textfield;
    Random random;
    
    int size,bombs;
    
    ArrayList<Integer> xPositions;
    ArrayList<Integer> yPositions;
    
    
    
    
    public Minesweeper(){
        size=10;
        bombs=15;
        
        xPositions = new ArrayList<Integer>();
        yPositions = new ArrayList<Integer>();
        
        random=new Random();
        
        for(int i=0;i<bombs;i++)
        {
            xPositions.add(random.nextInt(size));
            yPositions.add(random.nextInt(size));
        }
        
        for(int i=0;i<bombs;i++)
        {
            for(int j=i+1;j<bombs;j++)
            {
                if(xPositions.get(i)==xPositions.get(j) && yPositions.get(i)==yPositions.get(j))
                {
                    xPositions.set(j, random.nextInt(size));
                    yPositions.set(j, random.nextInt(size));
                    i=0;
                    j=0;
                }
            }
        }
        
        frame=new JFrame();   //Creating the frame from here on
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLayout(new BorderLayout());
        
        buttonPanel=new JPanel();
        buttonPanel.setVisible(true);
        buttonPanel.setLayout(new GridLayout(size,size));
        
        buttons=new JButton[size][size];
        for(int i=0;i<size;i++)
        {
            for(int j=0;j<size;j++)
            {
                buttons[i][j]=new JButton();
                buttons[i][j].setFocusable(false);
                buttons[i][j].setBackground(new Color(169,169,169));
                buttons[i][j].setFont(new Font("Arial", Font.BOLD,12));
                //buttons[i][j].addActionListener(this);
                buttons[i][j].setText("");
                buttonPanel.add(buttons[i][j]);
            }
        }
        
        frame.setSize(720,720);
        frame.add(buttonPanel);
        frame.revalidate(); //refreshes all components
        frame.setLocationRelativeTo(null); //centralizes frame
    }
}
