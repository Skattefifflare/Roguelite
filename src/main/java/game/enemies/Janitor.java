package game.enemies;
import java.util.*;
import graphics.*;
import utils.Vector2D;

public final class Janitor extends Enemy{

    private double attackRadius = 15;
    private double chaseRadius = 700;

    public Janitor(Vector2D startpos){
        super(
            startpos,
            new Vector2D(0.5, 0.5),
            8,
            50
        );
        animations = new EnumMap<>(Map.of(
            EnemyAnimation.idle, new Sprite("Enemy/Janitor/JanitorIdlefr", 32, 32, 5, 0.2 ),
            EnemyAnimation.run, new Sprite("Enemy/Janitor/JanitorRuns", 32, 32, 7, 0.05),
            EnemyAnimation.attack, new Sprite("Enemy/Janitor/JanitorAttacks", 32, 32, 8, 0.05)
        ));
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(animations.get(currentAnimation).getCurrentFrame());
    }

    @Override
    public void update(double delta){
        if (currentState instanceof IdleState){
            if (player == null)return;
            if (getPlayerDiff().getLength() < chaseRadius) currentState = new ChaseState();
        }
        else if (currentState instanceof ChaseState){
            if (getPlayerDiff().getLength() < attackRadius) currentState = new AttackState();
            else if (getPlayerDiff().getLength() > chaseRadius) currentState = new IdleState();
        }
        else if (currentState instanceof AttackState){
            if (stateDone) currentState = new ChaseState();
        }
        super.update(delta);
    }
}
