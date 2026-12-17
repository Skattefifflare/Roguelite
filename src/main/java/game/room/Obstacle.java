package game.room;
import java.util.List;

import game.Entity;
import geometry.AABB;
import graphics.Texture;
import utils.Vector2D;

public final class Obstacle extends Entity {
    Texture texture;
    private final AABB hitbox;

    public Obstacle(Texture texture, Vector2D position, Vector2D scale, AABB hitbox){
        super(position, scale, hitbox);
        this.hitbox = hitbox;
        this.texture = texture;
    }

    @Override
    public void update(double delta){}    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(texture);
    }

    @Override
    public AABB getHitBox(){
        return this.hitbox;
    }
}
