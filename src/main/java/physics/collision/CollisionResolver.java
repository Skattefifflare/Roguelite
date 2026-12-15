package physics.collision;

import game.Living;
import geometry.AABB;
import utils.Vector2D;


// TODO: Problem we need to make sure that some of our dudes are dudes and some bullets and this keeps working
public class CollisionResolver {
    
    public static void update(Living a, AABB b){
        Vector2D MTV = CollisionMath.getMTV(a.getHitBox(), b);
        a.translate(MTV.x,MTV.y);
    }

    static void livingVsSolid(Living a, AABB b){  
        Vector2D MTV = CollisionMath.getMTV(a.getHitBox(), b);
        a.translate(MTV.x,MTV.y); 
    }
}
