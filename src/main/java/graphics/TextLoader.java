package graphics;
import graphics.Texture;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public final class TextLoader {
    private static final Map<String, Font> fonts = new HashMap<>();

    private TextLoader() {}

    private static Font loadFont(String name) {
        try (var in = TextLoader.class.getResourceAsStream("/fonts/" + name + ".ttf")) {
            if (in == null) throw new IOException("no such resource");      // handled below
            return Font.createFont(Font.TRUETYPE_FONT, in);
        } catch (FontFormatException | IOException e) {
            System.err.println("Could not load font '" + name + "' (" + e.getMessage() + "), using the default font");
            return new Font(Font.SANS_SERIF, Font.PLAIN, 14);
        }
    }

    private static void pixelText(Graphics2D g, Font font) {
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        g.setFont(font);
    }

    /** The colour is drawn into the image, so Texture.color stays white and nothing is tinted. */
    public static Texture createTextTexture(String message, String fontName, FontSizes size, Color color) {
        Font font = fonts.computeIfAbsent(fontName, TextLoader::loadFont).deriveFont((float) size.value);

        var probe = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = probe.createGraphics();
        pixelText(g, font);
        FontMetrics fm = g.getFontMetrics();
        int width = Math.max(1, fm.stringWidth(message));
        int height = fm.getHeight();
        int baseline = fm.getAscent();
        g.dispose();

        var image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        g = image.createGraphics();
        pixelText(g, font);
        g.setColor(color);
        g.drawString(message, 0, baseline);
        g.dispose();
        return new Texture(image);
    }
}
