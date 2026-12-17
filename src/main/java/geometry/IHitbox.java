package geometry;
import utils.Vector2D;

/**
 * Interface for game Hitboxes
 * 
 * provides requirements for methods needed by a hitbox.
 * Uses double dispatch to choose intersection logic at runtime.
 * 
 * 
 * IHitbox
 */
public interface IHitbox {

        //Hitbox, point intersection
        boolean contains(Vector2D point);

        public boolean intersect(AABB other);
        public void setPosition(Vector2D oPos);

}
