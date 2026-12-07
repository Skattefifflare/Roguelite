package game.enemies;
import game.GameObject;
import geometry.AABB;
import utils.Vector2D;
import game.Living;


public abstract class Enemy extends Living {
    protected final double speed;
    protected       GameObject target;
    private         Healthbar healthbar;


    public Enemy(Vector2D position, Vector2D scale, double speed, double hp) {
        super(position, scale ,new AABB(1,100,100,16 *3,16*3), 30);
        this.speed = speed;
        healthbar = new Healthbar(new Vector2D(0, -8), hp);
        addChild(healthbar);
    }

    public void setTarget(GameObject target){
        this.target = target;
    }

    protected void enemyMove(GameObject target, double delta) {
        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        diff.normalize();

        super.move(Vector2D.multiply(diff, speed), delta);

        if (diff.x < 0){
            scale.x = -Math.abs(scale.x);
        }
        else if (diff.x > 0){
            scale.x = Math.abs(scale.x);
        }
    }
}
