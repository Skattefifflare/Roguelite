package game.enemies;
import java.util.*;
import graphics.*;
import utils.Vector2D;

public class Nerd extends Enemy{

    private double playerDist = 200;

    public Nerd (Vector2D startpos){
        super(startpos,
            new Vector2D(3, 3),
            200,
            50,
            new IdleState()
        );
        animations = new EnumMap<>(Map.of(
            EnemyAnimation.idle, new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 ),
            EnemyAnimation.run, new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05)
        ));
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
         out.add(animations.get(currentAnimation).getCurrentFrame());
    }

    @Override
    public void update(double delta){
        if (currentState instanceof IdleState){
            if (getPlayerDiff().getLength() < playerDist) currentState = new FleeState();
        }
        else if (currentState instanceof FleeState){
            if (getPlayerDiff().getLength() > playerDist) currentState = new IdleState();
        }
        super.update(delta);
    }
}
