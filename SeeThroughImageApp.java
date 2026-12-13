import java.awt.*;
import java.awt.image.*;
import java.io.*;
import java.net.*;
import javax.imageio.*;
import javax.swing.*;

public class SeeThroughImageApp extends JPanel {

    private static final String IMAGE_FILE_NAME = "images/bld.jpg";
    private BufferedImage bi;
    private final float[] scales = { 1f, 1f, 1f, 0.5f };
    private final float[] offsets = new float[4];
    private RescaleOp rop;

    public SeeThroughImageApp(URL imageSrc) {
        if (imageSrc != null) {
            try {
                BufferedImage img = ImageIO.read(imageSrc);
                if (img != null) {
                    int w = img.getWidth();
                    int h = img.getHeight();
                    bi = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g = bi.createGraphics();
                    g.drawImage(img, 0, 0, null);
                    g.dispose();
                } else {
                    System.out.println("Unsupported or unreadable image format: " + imageSrc);
                }
            } catch (IOException e) {
                System.out.println("Image could not be read: " + e.getMessage());
            }
        }
        setOpacity(0.5f);
    }

    @Override
    public Dimension getPreferredSize() {
        if (bi != null) {
            return new Dimension(bi.getWidth(), bi.getHeight());
        }
        return new Dimension(400, 300);
    }

    public void setOpacity(float opacity) {
        scales[3] = Math.max(0f, Math.min(1f, opacity));
        rop = new RescaleOp(scales, offsets, null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Dialog", Font.BOLD, 24));
        g2d.drawString("Java 2D is great!", 10, 80);

        if (bi != null) {
            g2d.drawImage(bi, rop, 0, 0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("See Through Image");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            URL imageSrc = null;
            File file = new File(IMAGE_FILE_NAME);
            if (file.exists()) {
                try {
                    imageSrc = file.toURI().toURL();
                } catch (MalformedURLException e) {
                    System.out.println("Invalid file URI: " + e.getMessage());
                }
            } else {
                System.out.println("File not found: " + file.getAbsolutePath());
            }

            SeeThroughImageApp canvas = new SeeThroughImageApp(imageSrc);
            JSlider opacitySlider = new JSlider(0, 100, 50);
            opacitySlider.addChangeListener(e -> {
                canvas.setOpacity(opacitySlider.getValue() / 100f);
                canvas.repaint();
            });

            frame.add(canvas, BorderLayout.CENTER);
            frame.add(opacitySlider, BorderLayout.SOUTH);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}