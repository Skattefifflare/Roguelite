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
        this(
            path, 
            null, 
            new Vector2D(1, 1), 
            Color.WHITE,
            false, 
            0.0, 
            new Vector2D(0, 0), 
            new Vector2D(0, 0)
        );
    }
    
    public Texture(String path, 
        Rectangle src, 
        Vector2D scale,
        Color color, 
        boolean horizontalFlip, 
        double rotation,
        Vector2D offset, 
        Vector2D origin) {

        this.image = ImageLoader.loadImage(path);
        this.src = src;
        this.scale = scale;
        this.color = color;
        this.horizontalFlip = horizontalFlip;
        this.rotation = rotation;
        this.offset = offset;
        this.origin = origin;
    }
}
