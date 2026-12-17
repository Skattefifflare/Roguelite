package physics.collision;

import game.Living;
import geometry.AABB;
import utils.Vector2D;

public class CollisionResolver {
    
    public static void update(Living a, AABB b){
        Vector2D MTV = CollisionMath.getMTV(a.getHitBox(), b);
        a.translate(MTV.x,MTV.y);
    }
}
