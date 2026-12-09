package game;
import java.util.*;

import geometry.AABB;
import graphics.*;
import utils.*;


public class Obstacle extends Entity {

    public Obstacle(Texture texture, Vector2D position, Vector2D scale){
        super(position, scale, new AABB(scale, position.x, position.y, texture.image.getWidth(), texture.image.getHeight()));
    }

    @Override
    public void update(double delta){

    }


    @Override
    protected final void queueTextures(List<Texture> out) {
    }
}
