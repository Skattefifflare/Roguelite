package graphics;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import utils.Vector2D;

public class Texture {
    // some of these should maybe be final but in order to prevent writing a 
    // bunch of getters and setters I will leave them all public and mutable
    public BufferedImage    image;
    public Rectangle        src;
    public Vector2D         scale;
    public Color            color;
    public boolean          horizontalFlip; // flipping x scale
    public double           rotation; //TODO: do modulo 2pi
    public Vector2D         offset;
    public Vector2D         origin;

    public Texture(String path) {
        this(ImageLoader.loadImage(path));
    }
    
    public Texture(BufferedImage image) {
        this(image, null, Vector2D.one(), Color.WHITE, false, 0.0, Vector2D.zero(), Vector2D.zero());
    }

    public Texture(
        BufferedImage image, 
        Rectangle src, 
        Vector2D scale, 
        Color color,
        boolean horizontalFlip, 
        double rotation, 
        Vector2D offset, 
        Vector2D origin) {
            
        this.image = image;
        this.src = src != null ? src : new Rectangle(0, 0, image.getWidth(), image.getHeight());
        this.scale = scale;
        this.color = color;
        this.horizontalFlip = horizontalFlip;
        this.rotation = rotation;
        this.offset = offset;
        this.origin = origin;
    }
}
