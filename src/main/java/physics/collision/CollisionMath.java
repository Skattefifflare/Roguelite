package physics.collision;

import utils.Vector2D;
import geometry.AABB;

public class CollisionMath {


    public static Vector2D getOverlap(AABB a, AABB b){
        double left = Math.max(a.left(), b.left());
        double top = Math.max(a.top(), b.top());
        double right = Math.min(a.right(), b.right());
        double bottom = Math.min(a.bottom(),b.bottom());

        return new Vector2D(right - left, bottom - top);
    }

    //returns the minimal translation vector (most suitable movement to get out of collision)
    public static Vector2D getMTV(AABB a, AABB b){

        Vector2D overlap = getOverlap(a, b);

        double dx = (a.left() + a.right()) / 2 - (b.left() + b.right()) / 2;
        double dy = (a.top() + a.bottom()) / 2 - (b.top() + b.bottom()) / 2;

        if (overlap.x < overlap.y) {
            return new Vector2D(Math.copySign(overlap.x, dx),0);
        }
            return new Vector2D(0,Math.copySign(overlap.y, dy));
    }
    
}
