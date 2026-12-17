package game;
import geometry.IHitbox;
import utils.Updateable;
import utils.Vector2D;

public abstract class Entity extends GameObject implements Updateable {
    protected IHitbox hitbox;
    public Entity(Vector2D position,Vector2D scale,IHitbox hitbox){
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

    public IHitbox getHitBox(){
        return this.hitbox;
    }
}
