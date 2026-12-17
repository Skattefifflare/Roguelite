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

public class Nerd extends Enemy {

    private double minDist = 50;     // För nära -> backa (valfritt)
    private double desiredDist = 110; // Lagom avstånd -> sluta jaga / sluta backa
    private double maxDist = 140;     // För långt bort -> börja jaga

    private ShootingComponent shooting;

    public Nerd(Vector2D startpos) {
        super(startpos,
            Vector2D.one(),
            new AABB(Vector2D.one(),startpos.x, startpos.y, 16, 16),
            10,
            50
        );
        shooting = new ShootingComponent(new WeaponStats(1, 70, 1), Team.ENEMY);
        animations = new EnumMap<>(Map.of(
                EnemyAnimation.idle, new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2),
                EnemyAnimation.run, new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05)
        ));
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(animations.get(currentAnimation).getCurrentFrame());
    }

    @Override
    public void update(double delta) {
        if (player == null) {
            super.update(delta);
            shooting.update(delta);
            return;
        }

        double dist = getPlayerDiff().getLength();

        if (currentState instanceof ChaseState) {
            // Sluta jaga när den kommit in på önskat avstånd
            if (dist <= desiredDist) {
                currentState = new IdleState();
            }
        } else if (currentState instanceof FleeState) {
            // Sluta backa när den kommit ut till önskat avstånd
            if (dist >= desiredDist) {
                currentState = new IdleState();
            }
        } else { // t.ex. IdleState
            if (dist > maxDist) {
                currentState = new ChaseState();
            } else if (dist < minDist) {
                currentState = new FleeState();
            }
        }

        // Skjut när spelaren är inom skjutavstånd (t.ex. under maxDist)
        if (dist <= maxDist) {
            shooting.shoot(position, player.position);
        }

        super.update(delta);
        shooting.update(delta);
    }
}