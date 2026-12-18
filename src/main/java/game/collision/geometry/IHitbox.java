package game.collision.geometry;

import utils.Vector2D;

/**
 * IHitbox
 * Interface for game Hitboxes
 * 
 * provides requirements for methods needed by a hitbox.
 * 
 * 
 * 
 * @author Jonathan Gustafsson
 */
public interface IHitbox {
    public boolean intersect(AABB other);

    public boolean contains(Vector2D point);
    public void setPosition(Vector2D oPos);
}
