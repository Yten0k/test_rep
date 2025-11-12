import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class DrawField {
    private final int size = 1000;
    private final String path =  System.getProperty("user.dir") + "\\src";//"C:\\Users\\Yten0chek\\IdeaProjects\\warship\\src";
    private String fileName;
    private File PathFile = new File(path);

    private BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
    private Graphics2D g2d = img.createGraphics();

    private final int sizePoint = 100;

    DrawField(int PlayerID){
        fileName = Integer.toString(PlayerID) + "_field.png";
    }

    public void DrawPlayerField(boolean[][] field){
        for(int y = 0; y<10;y++){
            for(int x = 0; x<10;x++){
                if(field[x][y]) g2d.setColor(Color.black);
                else g2d.setColor(Color.white);
                g2d.fillRect(y*sizePoint,x*sizePoint, sizePoint, sizePoint);

                g2d.setColor(Color.black);
                g2d.drawRect(y*sizePoint, x*sizePoint, sizePoint,sizePoint);
            }
        }
        DrawToFile();

    }

    public void DrawPlayerChangedField(int[] coordinate){
        int coordinateX = coordinate[0];
        int coordinateY = coordinate[1];

        g2d.setColor(Color.gray);
        g2d.fillRect(coordinateY*sizePoint, coordinateX*sizePoint, sizePoint, sizePoint);
        g2d.setColor(Color.black);
        g2d.drawRect(coordinateY*sizePoint, coordinateX*sizePoint, sizePoint,sizePoint);
        DrawToFile();
    }

    private void DrawToFile(){
        System.out.println("Field Drowed");
        try {
            ImageIO.write(img, "PNG", new File(PathFile, fileName));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
