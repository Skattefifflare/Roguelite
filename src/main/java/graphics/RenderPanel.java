package graphics;
 
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
 
import utils.Vector2D;
import utils.Viewport;
 
/**
 * Shows the finished frame (the view buffer) scaled by a whole-number zoom, centred, with black bars.
 * It never touches the scene: a repaint from the window system just blits the last frame again.
 */
final class RenderPanel extends JPanel {
    private record Layout(int zoom, int offX, int offY) {}
 
    private final BufferedImage view;
    private volatile Layout layout = new Layout(1, 0, 0);
 
    RenderPanel(BufferedImage view) {
        this.view = view;
        setBackground(Color.BLACK);
    }
 
    /** Panel pixels to virtual pixels. Room-local = this minus room.getWorldPosition(). */
    Vector2D screenToView(Vector2D s) {
        Layout l = layout;
        return new Vector2D((s.x() - l.offX) / l.zoom, (s.y() - l.offY) / l.zoom);
    }
 
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D screen = (Graphics2D) g.create();
        try {
            int w = getWidth(), h = getHeight();
            int zoom = Math.max(1, Math.min(w / Viewport.WIDTH, h / Viewport.HEIGHT));
            int offX = (w - Viewport.WIDTH * zoom) / 2;
            int offY = (h - Viewport.HEIGHT * zoom) / 2;
            layout = new Layout(zoom, offX, offY);
 
            screen.setColor(Color.BLACK);
            screen.fillRect(0, 0, w, h);
            screen.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            screen.drawImage(view, offX, offY, Viewport.WIDTH * zoom, Viewport.HEIGHT * zoom, null);
        } finally {
            screen.dispose();
            Toolkit.getDefaultToolkit().sync();
        }
    }
}
