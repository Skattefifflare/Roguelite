package game;
import java.awt.Color;
import java.util.List;
import graphics.ImageLoader;
import graphics.Texture;
import utils.Vector2D;

public class Hearts extends GameObject {
    private final Player    player;
    private final Texture   heart;
    private final double    padding = 10;

    public Hearts(Player player) {
        super(new Vector2D(16, 16), new Vector2D(7, 7));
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
