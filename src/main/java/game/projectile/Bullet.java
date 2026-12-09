package game.projectile;
import java.util.List;

import game.Entity;
import geometry.AABB;
import graphics.ImageLoader;
import graphics.Texture;
import utils.Vector2D;


public class Bullet extends Entity{
    private boolean active;
    private Texture bulletTexture;
    private Vector2D velocity;
    private double lifeSpan;


    //Add list of Effects


    public Bullet(){
        super(Vector2D.zero(), Vector2D.one(), new AABB(1, 0, 0, 8, 8));
        this.active = false;
        this.velocity = Vector2D.zero(); 

        bulletTexture = ImageLoader.loadTexture("bullet");
    }

    public void init(Vector2D startPos, Vector2D dir, WeaponStats stats){
        this.position.x = startPos.x;
        this.position.y = startPos.y;

        this.velocity = Vector2D.multiply(dir, stats.bulletSpeed);

        bulletTexture.setRotation(-Math.atan2(dir.x, dir.y) + (Math.PI / 2));
        this.active = true;
    }

    public void reset(){
        position = Vector2D.zero();
        velocity = Vector2D.zero();
        deactivate();
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        if(!active) return;
        out.add(bulletTexture);
    }

    @Override 
    public void update(double dt){
        if(!active) return;
        move(velocity, dt);
    }

    public void deactivate(){
        active = false;
    }

    public boolean isActive(){
        return active;
    }
}