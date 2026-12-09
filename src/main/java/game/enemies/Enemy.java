package game.enemies;
import geometry.AABB;
import utils.Vector2D;
import java.util.EnumMap;
import game.*;
import graphics.Sprite;


public abstract class Enemy extends Living {
    protected   double      speed;
    protected   Player      player;
    private     Healthbar   healthbar;
    protected   EnemyState  currentState;
    private     EnemyState  previousState;
    protected   boolean     stateDone;

    protected   EnemyAnimation currentAnimation;
    protected   EnumMap<EnemyAnimation, Sprite> animations;

    public Enemy(Vector2D pos, Vector2D scale, double speed, double hp, EnemyState currentState){
        super(
            pos,
            scale,
            new AABB(1, pos.x, pos.y, 16*3, 16*3), //magic nums :(
            30
        );
        this.speed = speed;
        this.currentState = currentState;
        healthbar = new Healthbar(new Vector2D(0, -8), hp);
        addChild(healthbar);
    }

    public final void setTarget(Player player){
        this.player = player;
    }

    @Override
    public void update(double delta){
        if (currentState != previousState){
            if (previousState != null) previousState.endState(this);
            previousState = currentState;
            currentState.startState(this);
        }
        stateDone = currentState.update(this, delta);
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
            throw new IllegalArgumentException("the enemy does not have the animation: " + animation.name());
        }
        currentAnimation = animation;
    }


    public Player getPlayer(){
        return player;
    }
    public double getspeed() {
        return speed;
    }

    public Vector2D getPlayerDiff(){
        return new Vector2D(player.position.x - position.x, player.position.y - position.y);
    }
}
