import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class LoadImageApp extends JPanel {
    BufferedImage img;

    public void paint(Graphics g){
        g.drawImage(img, 0,0,null);

    }

    public LoadImageApp(){
        try {
                img = ImageIO.read(new File(("main.jpg")));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Dimension getPrefferedSize(){
        if(img == null){
            return new Dimension(100,100);

        }else{
            return new Dimension(img.getWidth(null), img.getHeight(null));
        }
    }


}