package graphics;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.RescaleOp;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import utils.Vector2D;


public final class RenderHandler {
    private List<Renderable> objects;
    private RenderPanel panel;
    public RenderPanel getPanel(){return panel;}

    public RenderHandler() {
        objects = new ArrayList<>();
        panel = new RenderPanel(this);
    }

    public void queue(Renderable object){
        objects.add(object);
    }

    public void draw() {
        panel.repaint();
    }

    public void render(Graphics2D graphics) {
        setHints(graphics);

        //temporary background
        graphics.setColor(new Color(32, 25, 35));
        graphics.fillRect(0, 0, 1000, 1000);

        AffineTransform transform = new AffineTransform();
        for (var obj : objects) {drawObject(graphics, transform, obj, Vector2D.zero());} // potential to swap vectorzero for a camera
    }
    private void drawObject(Graphics2D graphics, AffineTransform transform, Renderable obj, Vector2D parentPos) {
        var newPos = Vector2D.add(obj.getPosition(), parentPos);

        for (var texture : obj.getTextures()) {
            double scaleX = obj.getScale().x * texture.scale.x;
            double scaleY = obj.getScale().y * texture.scale.y;
            Vector2D scalePiv = texture.scalePivot;
            Vector2D rotPiv = texture.rotationPivot;
            rotPiv = new Vector2D(
                scalePiv.x + scaleX * (rotPiv.x - scalePiv.x),
                scalePiv.y + scaleY * (rotPiv.y - scalePiv.y)
            );

            transform.setToIdentity();

            transform.translate(
                Math.round(newPos.x + texture.offset.x),
                Math.round(newPos.y + texture.offset.y)
            );
            transform.translate(rotPiv.x, rotPiv.y);
            transform.rotate(texture.getRotation());
            transform.translate(-rotPiv.x, -rotPiv.y);

            transform.translate(scalePiv.x, scalePiv.y);
            transform.scale(scaleX, scaleY);
            transform.translate(-scalePiv.x, -scalePiv.y);

            var color = texture.color;
            float[] channels = {color.getRed()/255, color.getGreen()/255, color.getBlue()/255, color.getAlpha()/255};
            float[] offsets = {0,0,0,0};

            BufferedImage tinted = new RescaleOp(channels, offsets, null).filter(texture.image, null);

            graphics.drawImage(tinted, transform,  null);
        }

        for (var child : obj.getChildren()) drawObject(graphics, transform, child, newPos);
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
