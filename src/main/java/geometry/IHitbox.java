package geometry;
import utils.Vector2D;

public interface IHitbox {
        boolean contains(Vector2D point);
        public void setPosition(Vector2D oPos);
        //boolean intersects(IHitbox this);
}
