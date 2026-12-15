package game.enemies;

import java.awt.Color;
import java.util.List;

import game.GameObject;
import graphics.ImageLoader;
import graphics.Texture;
import utils.Vector2D;


public class Healthbar extends GameObject{
    public Texture bar;
    private double maxHp;
    private double scaleX = 20;

    public Healthbar(Vector2D pos, double maxHp){
        super(pos, new Vector2D(1, 1));
        bar = ImageLoader.loadTexture("whitepixel");
        bar.color = Color.red;
        bar.scale = new Vector2D(16, 1);
        bar.offset.y = -3;
        this.maxHp = maxHp;
        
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
