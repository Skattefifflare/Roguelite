package game.objects.enemies;
import java.util.EnumMap;

import game.objects.Living;
import game.room.RoomContext;
import game.shooting.Team;
import graphics.Sprite;
import utils.Vector2D;


public abstract class Enemy extends Living {
    protected   double      speed;
    private     Healthbar   healthbar;
    protected   EnemyState  currentState;
    private     EnemyState  previousState;
    protected   EnemyAnimation currentAnimation = EnemyAnimation.idle; //idle is a required animation
    protected   EnumMap<EnemyAnimation, Sprite> animations;

    protected RoomContext context;

    public Enemy(Vector2D pos, double speed, double hp){
        super(
            pos,
            Team.ENEMY,
            30
        );
        this.speed = speed;

        
        this.currentState = new IdleState();
        currentAnimation = EnemyAnimation.idle;
        healthbar = new Healthbar(new Vector2D(0, 0), hp);
        addChild(healthbar);
    }
    
    public void bind(RoomContext context){this.context = context;}
    public Vector2D DistToPlayer(){ return context.playerCenter().subtract(position); }
    public void flip(boolean flipped){animations.get(currentAnimation).horizontalFlip = flipped;}

    public void update(double delta){
        if (currentState != previousState){
            if (previousState != null) previousState.endState(this);
            previousState = currentState;
            currentState.startState(this);
        }
        currentState.update(this, delta);
         
        healthbar.update(hp);
    }

    public void move(Vector2D vector,double delta){
        // TODO: is direction normalized? what to do with delta here?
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
    public double getspeed() {return speed;}

    protected Vector2D playerDistance(){
        return context.playerCenter().subtract(position);
    }
}
