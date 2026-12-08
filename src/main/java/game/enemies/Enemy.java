package game.enemies;
import geometry.AABB;
import utils.Vector2D;
import java.util.EnumMap;
import game.Living;
import game.Player;
import graphics.Sprite;


public abstract class Enemy extends Living {
    protected   double      speed;
    protected   Player      player;
    private     Healthbar   healthbar;
    private     EnemyState  currentState;
    private     EnemyAnimation      currentAnimation;
    protected   EnumMap<EnemyAnimation, Sprite>  animations;

    public Enemy(Vector2D pos, Vector2D scale, double speed, double hp, EnemyState currentState, EnemyAnimation currentAnimation){
        super(
            pos,
            scale,
            new AABB(1, pos.x, pos.y, 16*3, 16*3), //magic nums :(
            30
        );
        this.speed = speed;
        this.currentState = currentState;
        this.currentAnimation = currentAnimation;
        healthbar = new Healthbar(new Vector2D(0, -8), hp);
        addChild(healthbar);
    }

    public void setTarget(Player player){
        this.player = player;
    }

    @Override
    public void move(Vector2D vector,double delta){
        super.move(vector, delta);
    }

    public void animate(double delta){
        Sprite.play(delta, animations.get(currentAnimation), null);
    }
    public void setAnimation(EnemyAnimation animation){
        if (!animations.containsKey(animation)){
            throw new Exception("the enemy does not have the animation: " + animation.name());
        }
    }


    public Player getPlayer(){
        return player;
    }
    public double getspeed() {
        return speed;
    }

    /*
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
    */
}
