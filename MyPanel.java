import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MyPanel extends JPanel {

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
         int OFFSET = 1;
         if ((squareX!=x) || (squareY!=y)) {
             repaint(squareX,squareY,squareW+OFFSET,squareH+OFFSET);
             squareX=x;
             squareY=y;
             repaint(squareX,squareY,squareW+OFFSET,squareY+OFFSET);
         }
     }

     public Dimension getPreferredSize(){
         return new Dimension(250,200);
     }

     public void paintComponent(Graphics g){
         super.paintComponent(g);

         //drawing a text
         g.drawString("this is my custom panel", 10,20);
         g.setColor(Color.RED);
         g.fillRect(squareX,squareY,squareW,squareH);
         g.setColor(Color.BLACK);
         g.drawRect(squareX,squareY,squareW,squareH);
     }
}
