package graphics;
import javax.imageio.*;
import java.awt.image.*;
import java.io.*;


public class ImageLoader {

    /**
    * don't call this method unless you really need a BufferedImage.
    * new Texture() is probably what you want to use instead.
    */
    public static BufferedImage loadImage(String name) {
        try (var stream = ImageLoader.class.getResourceAsStream("/images/" + name + ".png")) { //to make path relative to ImageLoader
            if (stream == null) {
                System.err.println("Missing resource: /images/" + name + ".png");
                return null;
            }
            return ImageIO.read(stream);
        } catch (IOException e) {

            System.err.println("Could not read " + name);
            return null;
        }
    }
}
