package game.enemies;

import game.GameObject;
import utils.Updateable;
import utils.Vector2D;
import graphics.Texture;

public abstract class Enemy extends GameObject implements Updateable{
    public double hp;
    protected final double speed;
    protected GameObject target;
    protected Healthbar healthbar;


    public Enemy(Vector2D position, Vector2D scale, double speed) {
        super(position, scale);
        this.speed = speed;
        healthbar = new Healthbar(hp, 3, this.position);
    }
    public void setTarget(GameObject target){
        this.target = target;
    }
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
    }

    public void damage(double damage){
        hp -= damage;
        healthbar.update(-damage);
    }
    public boolean isDead() {
        return (hp <= 0) ? true : false;
    }
}
