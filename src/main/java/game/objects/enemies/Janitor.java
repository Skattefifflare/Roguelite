package game.objects.enemies;
import java.util.EnumMap;
import java.util.Map;
import graphics.Sprite;
import utils.Vector2D;

public final class Janitor extends Enemy{

    private double attackRadius = 30;
    private double chaseRadius = 700;

    public Janitor(Vector2D startpos){
        super(
            startpos,
            8,
            50
        );
        
        animations = new EnumMap<>(Map.of(
            EnemyAnimation.idle,    new Sprite("Enemy/Janitor/JanitorIdlefr",   32, 5, 0.2 ),
            EnemyAnimation.run,     new Sprite("Enemy/Janitor/JanitorRuns",     32, 7, 0.05),
            EnemyAnimation.attack,  new Sprite("Enemy/Janitor/JanitorAttacks",  32, 8, 0.05)
        ));
    }

    @Override
    public void update(double delta){
        var dist = playerDistance().getLength();
        
        if (currentState instanceof IdleState){
            if (!context.enemiesActive())return;  
            if (dist < chaseRadius) currentState = new ChaseState();
        }
        
        else if (currentState instanceof ChaseState){
            if (dist < attackRadius) currentState = new AttackState();
            else if (dist > chaseRadius) currentState = new IdleState();
        }
        
        else if (currentState instanceof AttackState a){
            if (a.attackFinished()) currentState = new ChaseState();
        }
        
        super.update(delta);
    }
}
