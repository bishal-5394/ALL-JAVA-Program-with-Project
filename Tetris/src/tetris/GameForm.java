
package tetris;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JFrame;
import javax.swing.KeyStroke;

public class GameForm extends JFrame {
    private GameArea ga;
    private GameThread gt;
    
    public GameForm() {
        
        initComponents();
        
        ga = new GameArea(gameAreaPlaceholder,10);
       
        this.add (ga);
        
        initControls();
        
     
    }
   private void initControls()
   {
       InputMap im = this.getRootPane().getInputMap();
       ActionMap am = this.getRootPane().getActionMap();
       
       im.put(KeyStroke.getKeyStroke("RIGHT"), "right");
       im.put(KeyStroke.getKeyStroke("LEFT"), "left");
       im.put(KeyStroke.getKeyStroke("UP"), "up");
       im.put(KeyStroke.getKeyStroke("DOWN"), "down");
       
    
       
       am.put("right", new AbstractAction(){
           @Override
           public void actionPerformed(ActionEvent e) {
              ga.moveBlockRight();
           }
           
       });
       am.put("left",new AbstractAction(){
           @Override
           public void actionPerformed(ActionEvent e) {
             ga.moveBlockLeft();
           }
           
       });
       am.put("up",new AbstractAction(){
           @Override
           public void actionPerformed(ActionEvent e) {
              ga.rotateBlock();
           }
           
       });
       am.put("down", new AbstractAction(){
           @Override
           public void actionPerformed(ActionEvent e) {
               ga.dropBlock();
           }
           
       });
   }
   public void startGame()
   {
       ga.initBackgroundArray();
       
        gt = new GameThread(ga, this);
        gt.start();
   }

  public void updateScore(int score)
  {
      scoreDisplay.setText("Score: "+score);
  }
      public void updateLevel(int level)
      {
         levelDisplay.setText("Level: "+level); 
      }
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jColorChooser1 = new javax.swing.JColorChooser();
        gameAreaPlaceholder = new javax.swing.JPanel();
        scoreDisplay = new javax.swing.JLabel();
        levelDisplay = new javax.swing.JLabel();
        btnMainMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));
        setResizable(false);

        gameAreaPlaceholder.setBackground(new java.awt.Color(255, 255, 255));
        gameAreaPlaceholder.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout gameAreaPlaceholderLayout = new javax.swing.GroupLayout(gameAreaPlaceholder);
        gameAreaPlaceholder.setLayout(gameAreaPlaceholderLayout);
        gameAreaPlaceholderLayout.setHorizontalGroup(
            gameAreaPlaceholderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 198, Short.MAX_VALUE)
        );
        gameAreaPlaceholderLayout.setVerticalGroup(
            gameAreaPlaceholderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 298, Short.MAX_VALUE)
        );

        scoreDisplay.setBackground(new java.awt.Color(238, 238, 238));
        scoreDisplay.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        scoreDisplay.setForeground(new java.awt.Color(0, 0, 0));
        scoreDisplay.setText("Score: 0");

        levelDisplay.setBackground(new java.awt.Color(204, 204, 204));
        levelDisplay.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        levelDisplay.setForeground(new java.awt.Color(0, 0, 0));
        levelDisplay.setText("Level: 1");

        btnMainMenu.setFont(new java.awt.Font("Lucida Fax", 1, 12)); // NOI18N
        btnMainMenu.setForeground(new java.awt.Color(0, 0, 0));
        btnMainMenu.setText("Main Menu");
        btnMainMenu.setFocusable(false);
        btnMainMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMainMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnMainMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(gameAreaPlaceholder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(levelDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scoreDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(62, 62, 62))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(gameAreaPlaceholder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(scoreDisplay)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(levelDisplay))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(btnMainMenu)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnMainMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMainMenuActionPerformed
        gt.interrupt();
        this.setVisible(false);
        Tetris.showStartup();
        
    }//GEN-LAST:event_btnMainMenuActionPerformed

   
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater( new Runnable() {
            
            public void run(){
            new GameForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMainMenu;
    private javax.swing.JPanel gameAreaPlaceholder;
    private javax.swing.JColorChooser jColorChooser1;
    private javax.swing.JLabel levelDisplay;
    private javax.swing.JLabel scoreDisplay;
    // End of variables declaration//GEN-END:variables
}
