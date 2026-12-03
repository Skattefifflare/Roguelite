package game.enemies;

import game.GameObject;
import geometry.AABB;
import utils.Updateable;
import utils.Vector2D;
import graphics.Texture;
import game.Entity;

public abstract class Enemy extends Entity {
    public double hp;
    protected final double speed;
    protected GameObject target;
    public Healthbar healthbar;


    public Enemy(Vector2D position, Vector2D scale, double speed, double hp) {
            super(position, scale ,new AABB(1,100,100,16 *3,16*3)); 

        //super(position, scale);
        this.hp = hp;
        this.speed = speed;
        healthbar = new Healthbar(position, hp, 30);
    }
    public void setTarget(GameObject target){
        this.target = target;
    }
    protected void enemyMove(GameObject target, double delta) {
        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        diff.normalize();

        super.move(Vector2D.multiply(diff, speed), delta );

        if (diff.x < 0){
            scale.x = -Math.abs(scale.x);
        }
        else if (diff.x > 0){
            scale.x = Math.abs(scale.x);
        }
    }

    public void damage(double damage){
        hp -= damage;
    }
    public boolean isDead() {
        return (hp <= 0) ? true : false;
    }
}
