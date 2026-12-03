package game.enemies;

import graphics.ImageLoader;
import graphics.Texture;
import game.GameObject;

import java.awt.Color;
import java.util.List;
import utils.Vector2D;


public class Healthbar extends GameObject{
    public Texture bar;
    private double maxHp;
    private double scaleX = 20;

    public Healthbar(Vector2D pos, double maxHp){
        super(pos, new Vector2D(1, 1));
        bar = ImageLoader.loadTexture("whitepixel");
        bar.color = Color.red;
        this.maxHp = maxHp;
        bar.scale = new Vector2D(16, 3);
    }
    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(bar);
    }

    public void update(Vector2D pos, double currentHp){
        bar.scale.x = (currentHp/maxHp) * scaleX;
        position = pos;
    }
}
