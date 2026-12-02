package game.enemies;

import graphics.ImageLoader;
import graphics.Texture;
import game.GameObject;
import java.util.List;
import java.util.Vector;

import utils.Vector2D;


public class Healthbar extends GameObject{
    public Texture bar;
    private double maxHp;
    private double hp;
    private double width;

    public Healthbar(Vector2D pos, double maxHp){
        super(pos, new Vector2D(1, 1));
        bar = ImageLoader.loadTexture("whitepixel");
        this.maxHp = this.hp = maxHp;
        bar.scale = new Vector2D(20, 1);
    }
    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(bar);
    }

    public void update(Vector2D pos, double currentHp){
        hp = currentHp;
        //bar.scale.x = (hp/maxHp) * width;
        position = pos;
    }
}
