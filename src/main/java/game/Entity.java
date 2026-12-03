package game;
import utils.Updateable;
import utils.Vector2D;
import geometry.AABB;

public abstract class Entity extends GameObject implements Updateable {
    protected AABB hitbox;
    public Entity(Vector2D position,Vector2D scale,AABB hitbox){
        super(position, scale);
        this.hitbox = hitbox;
    }

    protected void move(Vector2D vector,double delta){
        double dx = vector.x * delta;
        double dy = vector.y  * delta;

        translate(dx,dy);
    }

    public void translate(double dx, double dy){
        position.x += dx;
        position.y += dy;
        hitbox.setPosition(position);
    }

    public AABB getHitBox(){
        return this.hitbox;
    }
}
