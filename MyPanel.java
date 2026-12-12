import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MyPanel extends JPanel {

    RedSquare redSquare = new RedSquare();

    private int squareX = 50;
    private int squareY = 50;
    private int squareW = 20;
    private int squareH = 20;



     public MyPanel(){
         setBorder(BorderFactory.createLineBorder(Color.black));
         addMouseListener(new MouseAdapter() {
             public void mousePressed(MouseEvent e){
                 moveSqure(e.getX(), e.getY());
             }
         });

         addMouseListener(new MouseAdapter() {

             public void mouseDragged(MouseEvent e) {
                 moveSqure(e.getX(), e.getY());
             }
         });
     }

     private void moveSqure(int x, int y){

         // Current square state, stored as final variables
         // to avoid repeat invocations of the same methods.
         final int CURR_X = redSquare.getX();
         final int CURR_Y = redSquare.getY();
         final int CURR_W = redSquare.getWidth();
         final int CURR_H = redSquare.getHeight();
         int OFFSET = 1;
         if ((CURR_X!=x) || (CURR_Y!=y)) {
             repaint(CURR_X,CURR_Y,CURR_W+OFFSET,CURR_H+OFFSET);
             redSquare.setX(x);
             redSquare.setY(y);
             repaint(CURR_X,CURR_Y,CURR_W+OFFSET,CURR_H+OFFSET);
         }
     }

     public Dimension getPreferredSize(){
         return new Dimension(250,200);
     }

     public void paintComponent(Graphics g){
         super.paintComponent(g);

         //drawing a text
         g.drawString("this is my custom panel", 10,20);

         redSquare.paintSquare(g);
     }
}
