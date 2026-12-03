package game;

import graphics.Sprite;
import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import input.InputFacade;
import input.KeyActions;
import java.awt.Color;
import java.util.List;
import utils.Updateable;
import utils.Vector2D;

public class Player extends GameObject implements Updateable {
    private Sprite idle_sprite = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2);
    private Sprite run_sprite = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
    private Sprite currentSprite;
    private Texture text;
    private int speed = 250;

    private int maxHp = 3;
    private int hp = 3;
    private double hpCoolDownTimer = 0.0;
    private double hpCoolDownDuration = 1.5;
    private boolean dead = false;

    public Player() {
        super(new Vector2D(100.0, 100.0), new Vector2D(3.0, 3.0));
        this.currentSprite = this.idle_sprite;
        this.text = TextHandler.createTextTexture("hello world", "MinecraftSeven", FontSizes.medium, Color.WHITE);
        this.text.scale = new Vector2D(0.5, 0.5);
        this.text.offset.y = -50.0;
    }

    public int getHp() {
        return this.hp;
    }

    public int getMaxHp() {
        return this.maxHp;
    }

    public boolean isDead() {
        return this.dead;
    }

    public void takeDamage(int amount) {
        if (this.dead || this.hpCoolDownTimer > 0.0 || amount <= 0) {
            return;
        }

        this.hp = Math.max(0, this.hp - amount);
        this.hpCoolDownTimer = this.hpCoolDownDuration;

        if (this.hp == 0) {
            this.die();
        }
    }

    private void die() {
        this.dead = true;
        this.text = TextHandler.createTextTexture("DEAD", "MinecraftSeven", FontSizes.medium, Color.RED);
        this.text.scale = new Vector2D(0.5, 0.5);
        this.text.offset.y = -50.0;
    }

    protected final void queueTextures(List<Texture> out) {
        out.add(this.currentSprite.getCurrentFrame());
        out.add(this.text);
    }

    public void update(double delta) {
        if (this.hpCoolDownTimer > 0.0) {
            this.hpCoolDownTimer = Math.max(0.0, this.hpCoolDownTimer - delta);
        }

        if (this.dead) {
            this.updateSprite(delta, this.idle_sprite);
            return;
        }

        Vector2D direction = this.getDirection();
        this.move(direction, delta);

        if (direction.getLength() != 0.0) {
            this.updateSprite(delta, this.run_sprite);
        } else {
            this.updateSprite(delta, this.idle_sprite);
        }

        if (direction.x < 0.0) {
            this.scale.x = -Math.abs(this.scale.x);
        } else if (direction.x > 0.0) {
            this.scale.x = Math.abs(this.scale.x);
        }
    }

    private Vector2D getDirection() {
        Vector2D direction = new Vector2D(
                (double) ((InputFacade.pressed(KeyActions.moveRight) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveLeft) ? 1 : 0)),
                (double) ((InputFacade.pressed(KeyActions.moveDown) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveUp) ? 1 : 0))
        );
        direction.normalize();
        return direction;
    }

    private void move(Vector2D direction, double delta) {
        this.position.x += direction.x * (double) this.speed * delta;
        this.position.y += direction.y * (double) this.speed * delta;
    }

    private void updateSprite(double delta, Sprite new_sprite) {
        if (new_sprite != null && this.currentSprite != new_sprite) {
            this.currentSprite.reset();
            this.currentSprite = new_sprite;
            this.currentSprite.update(delta);
        } else {
            this.currentSprite.update(delta);
        }
    }
}
