package game.level;
import java.util.*;

import game.Entity;
import geometry.AABB;
import graphics.*;
import utils.*;

public final class Obstacle extends Entity {
    Texture texture;

    public Obstacle(Texture texture, Vector2D position, Vector2D scale, AABB hitbox){
        super(position, scale, hitbox);
        this.texture = texture;
    }

    @Override
    public void update(double delta){}    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(texture);
    }
}
