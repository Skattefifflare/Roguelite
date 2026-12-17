package game.enemies;
import java.util.EnumMap;

import game.Living;
import game.Player;
import game.projectile.Team;
import geometry.AABB;
import graphics.Sprite;
import utils.Vector2D;


public abstract class Enemy extends Living {
    protected   double      speed;
    protected   Player      player;
    private     Healthbar   healthbar;
    protected   EnemyState  currentState;
    private     EnemyState  previousState;
    protected   boolean     stateDone;
    protected   EnemyAnimation currentAnimation = EnemyAnimation.idle;
    protected   EnumMap<EnemyAnimation, Sprite> animations;

    public Enemy(Vector2D pos, Vector2D scale, AABB hitbox,double speed, double hp){

        super(
            pos,
            scale,
            hitbox,
            30,
            Team.ENEMY
        );
        this.speed = speed;
        this.currentState = new IdleState();
        currentAnimation = EnemyAnimation.idle;
        healthbar = new Healthbar(new Vector2D(0, 0), hp);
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

        healthbar.update(hp);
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

    // Vector showing distance between player and enemy
    public Vector2D getPlayerDiff(){
        return new Vector2D(player.position.x - position.x, player.position.y - position.y); 
    }


    public void flipSprite(boolean flip){
        animations.get(currentAnimation).flipX(flip);
    }
}
