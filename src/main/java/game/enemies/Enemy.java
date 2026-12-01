package game.enemies;

import game.GameObject;
import utils.Updateable;
import utils.Vector2D;

public abstract class Enemy extends GameObject implements Updateable{
    public int hp;
    protected final double speed;


    public Enemy(Vector2D position, Vector2D scale, double speed) {
        super(position, scale);
        this.speed = speed;
    }
<<<<<<< HEAD

    protected void move(GameObject target, double delta) {
        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        diff.normalize();

        position.x += diff.x * speed * delta;
        position.y += diff.y * speed * delta;

        if (diff.x < 0){
            scale.x = -Math.abs(scale.x);
        }
        else if (diff.x > 0){
            scale.x = Math.abs(scale.x);
        }
=======
    public void setFacing() {
         facingLeft = (direction.x < 0) ? true : false;
    }
    public void update(double delta) {
    position.x += direction.x * speed * delta;
    position.y += direction.y * speed * delta;
    setFacing();
>>>>>>> a77c375db1c46640b8d4776945886f8b0be399f1
    }
}
