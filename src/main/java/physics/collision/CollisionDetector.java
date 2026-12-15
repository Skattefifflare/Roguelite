package physics.collision;

import geometry.AABB;


//Do we need you? can we rehash you? 
final class CollisionDetector {
    private CollisionDetector(){}

    static boolean intersects(AABB first, AABB other){
        double overlapX = Math.min(first.right(), other.right()) - Math.max(first.left(), other.left());
        double overlapY = Math.min(first.bottom(), other.bottom()) - Math.max(first.top(), other.top());

        return !(overlapX <= 0 || overlapY <= 0);
    }
}
