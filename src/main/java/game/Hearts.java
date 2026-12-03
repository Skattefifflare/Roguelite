package game;
import java.awt.Color;
import java.util.List;
import graphics.ImageLoader;
import graphics.Texture;
import utils.Vector2D;

public class Hearts extends GameObject {
    private final Player    player;
    private final Texture   heart;
    private final double    padding = 40;

    public Hearts(Player player) {
        super(new Vector2D(16, 16), new Vector2D(5, 5));
        this.player = player;
        this.heart = ImageLoader.loadTexture("heart"); //ImageLoader tar redan hand om att skapa texturer.
    }

    @Override
    protected void queueTextures(List<Texture> out) {
        for (int i = 0; i < player.getHp(); i++) {
            var heartInstance = new Texture(heart.image, Color.white, new Vector2D(padding*i, 0)); //skapar kopior av heart och spacear med padding
            out.add(heartInstance);
        }
    }
}

/*
private final Player player;
private final BufferedImage heartImage;
private final double heartScale = 4.0;
private final double spacing = 40.0;

public Hearts(Player player) {
    super(new Vector2D(16.0, 16.0), new Vector2D(1.0, 1.0));
    this.player = player;
    this.heartImage = loadHeartImage();
}

private static BufferedImage loadHeartImage() {
    try (InputStream stream = Hearts.class.getResourceAsStream("/images/heart.png")) {
        if (stream != null) {

            return ImageIO.read(stream);
        }
    } catch (IOException ignored) {
    }

    BufferedImage fallback = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = fallback.createGraphics();
    g.setColor(new Color(220, 45, 65));
    g.fillRect(2, 3, 12, 10);
    g.dispose();
    return fallback;
}

@Override
protected void queueTextures(List<Texture> out) {
    int currentHp = this.player.getHp();
    for (int i = 0; i < currentHp; i++) {
        Texture heartTex = new Texture(
                this.heartImage,
                Color.white,
                new Vector2D(i * this.spacing, 0.0),
                new Vector2D(this.heartScale, this.heartScale),
                new Vector2D(0.0, 0.0)
        );
        out.add(heartTex);
    }
}*/
