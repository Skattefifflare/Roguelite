package graphics;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.RescaleOp;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import game.objects.GameObject;
import utils.Vector2D;
import utils.Viewport;

public final class RenderHandler {
    private record TintKey(BufferedImage image, int rgb) {}

    private static final Color BACKGROUND = new Color(32, 25, 35);
    private static final AffineTransform IDENTITY = new AffineTransform();

    private final List<GameObject> objects = new CopyOnWriteArrayList<>();
    private final Map<TintKey, BufferedImage> tintCache = new HashMap<>();

    private final BufferedImage view =
            new BufferedImage(Viewport.WIDTH, Viewport.HEIGHT, BufferedImage.TYPE_INT_RGB);
    private final Graphics2D vg = view.createGraphics();
    private final AffineTransform tx = new AffineTransform();
    private final RenderPanel panel = new RenderPanel(view);

    public RenderHandler() {
        vg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        vg.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
    }

    public JPanel getPanel() { return panel; }

    public void queue(GameObject object)      { objects.add(object); }
    public void queueFirst(GameObject object) { objects.add(0, object); }
    public void dequeue(GameObject object)    { objects.remove(object); }

    /** Panel pixels to virtual pixels. Room-local = this minus room.getWorldPosition(). */
    public Vector2D screenToView(Vector2D s) { return panel.screenToView(s); }

    /** Renders one frame and returns when it is on screen. Call from the game thread. */
    public void draw() {
        Runnable frame = () -> {
            renderScene();
            panel.paintImmediately(0, 0, panel.getWidth(), panel.getHeight());
        };
        try {
            if (SwingUtilities.isEventDispatchThread()) frame.run();
            else SwingUtilities.invokeAndWait(frame);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e.getCause());
        }
    }

    private void renderScene() {
        vg.setTransform(IDENTITY);
        vg.setComposite(AlphaComposite.SrcOver);
        vg.setColor(BACKGROUND);
        vg.fillRect(0, 0, Viewport.WIDTH, Viewport.HEIGHT);
        for (GameObject o : objects) drawObject(o, 0, 0);
    }

    private void drawObject(GameObject obj, double parentX, double parentY) {
        double x = parentX + obj.position.x(), y = parentY + obj.position.y();
        for (Texture    t : obj.textures()) drawTexture(t, x, y);
        for (GameObject c : obj.children()) drawObject(c, x, y);
    }

    private void drawTexture(Texture t, double x, double y) {
        int alpha = t.color.getAlpha();
        if (alpha == 0) return;

        Rectangle s = t.src;
        double ox = t.origin.x() * s.width, oy = t.origin.y() * s.height;   // pivot in frame pixels
        double sx = t.horizontalFlip ? -t.scale.x() : t.scale.x();

        // pixel = translate(position + offset) * translate(pivot) * rotate * scale/flip * translate(-pivot)
        tx.setToTranslation(Math.round(x + t.offset.x()) + ox, Math.round(y + t.offset.y()) + oy);
        tx.rotate(t.rotation);
        tx.scale(sx, t.scale.y());
        tx.translate(-ox, -oy);
        vg.setTransform(tx);

        if (alpha != 255) vg.setComposite(AlphaComposite.SrcOver.derive(alpha / 255f));
        vg.drawImage(tinted(t.image, t.color.getRGB() & 0xFFFFFF),
                0, 0, s.width, s.height,
                s.x, s.y, s.x + s.width, s.y + s.height, null);
        if (alpha != 255) vg.setComposite(AlphaComposite.SrcOver);
    }

    /** White is no tint. Alpha is applied with a composite, so the cache only varies with RGB. */
    private BufferedImage tinted(BufferedImage image, int rgb) {
        if (rgb == 0xFFFFFF) return image;
        return tintCache.computeIfAbsent(new TintKey(image, rgb), k -> {
            float[] factors = {(rgb >> 16 & 0xFF) / 255f, (rgb >> 8 & 0xFF) / 255f, (rgb & 0xFF) / 255f, 1f};
            return new RescaleOp(factors, new float[4], null).filter(image, null);
        });
    }
}
