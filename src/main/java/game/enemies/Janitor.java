package game.enemies;
import java.util.*;
import graphics.*;
import utils.Vector2D;

public final class Janitor extends Enemy{

    private double attackRadius = 8;
    private double chaseRadius = 700;

    public Janitor(Vector2D startpos){
        super(
            startpos,
            Vector2D.one(),
            8,
            50
        );
        animations = new EnumMap<>(Map.of(
            EnemyAnimation.idle, new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 ),
            EnemyAnimation.run, new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05),
            EnemyAnimation.attack, new Sprite("BIRDMANATTACK", 16, 16, 8, 0.05)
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
