package game.enemies;

import graphics.ImageLoader;
import graphics.Texture;
import game.GameObject;
import java.util.List;
import utils.Vector2D;


public class Healthbar extends GameObject{
    public Texture bar;
    private double width;
    private double height;

    public Healthbar(double width, double height, Vector2D pos){
        super(pos, new Vector2D(width, height));
        bar = ImageLoader.loadTexture("whitepixel.png");
        this.width = width;
        this.height = height;
    }
    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(bar);
    }

    public void update(double change){
        width += change;
        bar.scale.x = width;
    }
}
