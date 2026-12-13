import javax.swing.*;

public class main {

     public static void main(String[] args){

           SwingUtilities.invokeLater(new Runnable() {
               @Override
               public void run() {
                   createAndShowGUI();
               }
           });
     }

     public static void createAndShowGUI(){
         JFrame f = new JFrame("Swing paint");
         f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         f.add(new LoadImageApp());
         f.pack();
         f.setVisible(true);
     }
}
