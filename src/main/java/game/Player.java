package game;

import java.awt.Color;
import java.util.List;

import game.projectile.ShootingComponent;
import game.projectile.Team;
import game.projectile.WeaponStats;
import geometry.AABB;
import graphics.Sprite;
import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import utils.Vector2D;

public class Player extends Living {
    private Sprite spriteIdle;
    private Sprite spriteRun;
    private Sprite currentSprite;

    private Texture text;
    private double speed;

    private ShootingComponent shooting;

    public Player() {
        super(new Vector2D(100, 100), Vector2D.one(), new AABB(Vector2D.one(), 100, 100, 16 * 3, 16 * 3), 3, Team.PLAYER);
        spriteIdle = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2);
        spriteRun = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        currentSprite = spriteIdle;

        text = TextHandler.createTextTexture("hello world", "MinecraftSeven", FontSizes.medium, Color.WHITE);
        text.scale = new Vector2D(0.5, 0.5);
        speed = 50;

        shooting = new ShootingComponent(new WeaponStats(0.4, 100, 10), Team.PLAYER);
    }

    @Override
    public void die() {
        this.text = TextHandler.createTextTexture("DEAD", "MinecraftSeven", FontSizes.medium, Color.RED);
        this.text.scale = new Vector2D(0.5, 0.5);
        this.text.offset.y = -50.0;
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(currentSprite.getCurrentFrame());
        out.add(text);
    }

    @Override
    public void update(double delta) {
        if (isDead()) {
            currentSprite = Sprite.play(delta, currentSprite, spriteIdle);
            return;
        }
        shooting.update(delta);
    }

    public void moveInDirection(Vector2D direction, double delta) {
        if (isDead()) {
            currentSprite = Sprite.play(delta, currentSprite, spriteIdle);
            return;
        }

        Vector2D dir = direction != null
                ? new Vector2D(direction.x, direction.y)
                : Vector2D.zero();
        dir.normalize();

        super.move(Vector2D.multiply(dir, speed), delta);

        if (dir.getLength() != 0) {
            currentSprite = Sprite.play(delta, currentSprite, spriteRun);
        } else {
            currentSprite = Sprite.play(delta, currentSprite, spriteIdle);
        }

        if (dir.x > 0) {
            currentSprite.flipX(false);
        } else if (dir.x < 0) {
            currentSprite.flipX(true);
        }
    }

    public void shootTowards(Vector2D localTarget) {
        if (isDead() || localTarget == null) {
            return;
        }
        shooting.shoot(new Vector2D(position.x, position.y), localTarget);
    }

    public void forceMove(double delta) {
        currentSprite = Sprite.play(delta, currentSprite, spriteRun);
        super.move(Vector2D.multiply(new Vector2D(1, 0), speed / 2), delta);
    }

    public void forceWalk(double delta) {
        position.x += 2;
        currentSprite = Sprite.play(delta, currentSprite, spriteRun);
    }
}