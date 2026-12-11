package graphics;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.awt.Graphics2D;

import utils.Vector2D;

public class Texture {
    public BufferedImage image;
    public Vector2D offset;
    public Vector2D scale;
    public Vector2D scalePivot;
    private double rotation;
    public Vector2D rotationPivot;
    public Color color;

    public boolean flipX;

    public Texture(BufferedImage image) {
        this(image, Color.white);
    }
    public Texture(BufferedImage image, Color color){
        this(image, color, Vector2D.zero());
    }
    public Texture(BufferedImage image, Color color, Vector2D offset) {
        this(image, color, offset, Vector2D.one());
    }
    public Texture(BufferedImage image, Color color, Vector2D offset, Vector2D scale) {
        this(image, color, offset, scale, new Vector2D(image.getWidth()/2,0)); //image.getWidth()/2, image.getHeight()
    }
    public Texture(BufferedImage image, Color color, Vector2D offset, Vector2D scale, Vector2D scalePivot) {
        this(image, color,offset, scale, scalePivot, 0);
    }
    public Texture(BufferedImage image, Color color, Vector2D offset, Vector2D scale, Vector2D scalePivot, double rotation) {
        this(image, color,offset, scale, scalePivot, rotation, new Vector2D(image.getWidth()/2, image.getHeight()/2));
    }
    public Texture(BufferedImage image, Color color, Vector2D offset, Vector2D scale, Vector2D scalePivot, double rotation, Vector2D rotationPivot) {
        this.image = toArgb(image);
        this.offset = offset;
        this.scale = scale;
        this.scalePivot = scalePivot;
        this.rotation = rotation;
        this.rotationPivot = rotationPivot;
        this.color = color;
    }

    public Texture(Texture texture) {
        this(texture.image, texture.color, texture.offset.copy(), texture.scale.copy(),
             texture.scalePivot.copy(), texture.rotation, texture.rotationPivot.copy());
        this.flipX = texture.flipX;
    }
    private static BufferedImage toArgb(BufferedImage src) {
        if (src.getType() == BufferedImage.TYPE_INT_ARGB) return src;
        BufferedImage dst = new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = dst.createGraphics();
        g.drawImage(src, 0, 0, null);
        g.dispose();
        return dst;
    }

    public double getRotation() {return rotation;}
    public void setRotation(double radians) {rotation = radians % (2 * Math.PI);}
    public void rotate(double radians) {rotation = (rotation + radians % (2*Math.PI));}
    public Vector2D getSize(){
        return new Vector2D(image.getWidth(), image.getHeight());
    }

}
