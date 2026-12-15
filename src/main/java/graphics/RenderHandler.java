package graphics;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.RescaleOp;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.Vector2D;
import utils.*;
import java.util.concurrent.CopyOnWriteArrayList;

public final class RenderHandler {
    private record TintKey(BufferedImage image, int argb) {}

    private final List<Renderable> objects;
    private final Map<TintKey, BufferedImage> tintCache = new HashMap<>();
    private final RenderPanel panel;

    public RenderPanel getPanel() { return panel; }

    public RenderHandler() {
        objects = new CopyOnWriteArrayList<>(); 
        panel = new RenderPanel(this);
    }

    public void queue(Renderable object) {
        objects.add(object);
    }
    public void queueFirst(Renderable object) {
        objects.add(0, object);
    }
    public void dequeue(Renderable object){
        objects.remove(object);
    }

    public void draw() {
        panel.repaint();
    }

    public void render(Graphics2D graphics) {
        setHints(graphics);

        // temporary background
        graphics.setColor(new Color(32, 25, 35));
        graphics.fillRect(0, 0, ScreenSize.getWidth(), ScreenSize.getHeight());

        var transform = new AffineTransform();
        for (var obj : objects) {
            drawObject(graphics, transform, obj, Vector2D.zero(), Vector2D.one());
        }
    }

    private void drawObject(Graphics2D graphics, AffineTransform transform, Renderable obj, Vector2D parentPos, Vector2D parentScale) {
        var newPos = new Vector2D(
                parentPos.x + obj.getPosition().x * parentScale.x,
                parentPos.y + obj.getPosition().y * parentScale.y
            );
        
            var newScale = new Vector2D(
                parentScale.x * obj.getScale().x,
                parentScale.y * obj.getScale().y
            );
        
            for (var texture : obj.getTextures()) {
                drawTexture(graphics, transform, texture, newScale, newPos);
            }
        
            for (var child : obj.getChildren()) {
                drawObject(graphics, transform, child, newPos, newScale);
            }
    }

    private void drawTexture(Graphics2D graphics, AffineTransform transform, Texture texture, Vector2D objScale, Vector2D pos) {
        double scaleX = objScale.x * texture.scale.x * (texture.flipX ? -1 : 1);
        double scaleY = objScale.y * texture.scale.y;
        
        Vector2D scalePiv = texture.scalePivot;
        Vector2D rotPiv = texture.rotationPivot;
        rotPiv = new Vector2D(
            scalePiv.x + scaleX * (rotPiv.x - scalePiv.x),
            scalePiv.y + scaleY * (rotPiv.y - scalePiv.y)
        );

        transform.setToIdentity();
        
        transform.translate(pos.x, pos.y);
        transform.scale(objScale.x, objScale.y);
        transform.translate(texture.offset.x, texture.offset.y);
        
        transform.translate(rotPiv.x, rotPiv.y);
        transform.rotate(texture.getRotation());
        transform.translate(-rotPiv.x, -rotPiv.y);
        
        transform.translate(scalePiv.x, scalePiv.y);
        transform.scale(
            texture.flipX ? -texture.scale.x : texture.scale.x,
            texture.scale.y
        );
        transform.translate(-scalePiv.x, -scalePiv.y);

        graphics.drawImage(tinted(texture), transform, null);
    }

    private BufferedImage tinted(Texture texture) {
        int argb = texture.color.getRGB();
        if (argb == 0xFFFFFFFF) return texture.image; // white = no tint, skip filter
        return tintCache.computeIfAbsent(new TintKey(texture.image, argb), k -> {
            Color c = texture.color;
            float[] channels = {c.getRed() / 255f, c.getGreen() / 255f, c.getBlue() / 255f, c.getAlpha() / 255f};
            return new RescaleOp(channels, new float[4], null).filter(texture.image, null);
        });
    }

    private void setHints(Graphics2D graphics) {
        graphics.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_OFF
        );
        graphics.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
        );
    }
}
