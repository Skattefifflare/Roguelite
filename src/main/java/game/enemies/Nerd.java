package game.enemies;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import game.projectile.ShootingComponent;
import game.projectile.Team;
import game.projectile.WeaponStats;
import geometry.AABB;
import graphics.Sprite;
import graphics.Texture;
import utils.Vector2D;

public class Nerd extends Enemy{

    private double playerDist = 200;
    private ShootingComponent shooting;

    public Nerd (Vector2D startpos){
        super(startpos,
            Vector2D.one(),
            new AABB(Vector2D.one(),startpos.x, startpos.y, 16, 16),
            10,
            50
        );
        shooting = new ShootingComponent(new WeaponStats(3.4, 20, 1), Team.ENEMY);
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
            if (player == null)return;
            if (getPlayerDiff().getLength() < playerDist) currentState = new FleeState();
            shooting.shoot(position, player.position);
        }
        else if (currentState instanceof FleeState){
            if (getPlayerDiff().getLength() > playerDist) currentState = new IdleState(); 
        }
        super.update(delta);
        shooting.update(delta);
    }
}
