package physics.collision;

import game.Entity;
import utils.Vector2D;
import geometry.AABB;

public class CollisionResolver {
    
    public static void update(Entity a, AABB b){

        Vector2D MTV = CollisionMath.getMTV(a.getHitBox(), b);
        a.translate(MTV.x,MTV.y);
    }
}
