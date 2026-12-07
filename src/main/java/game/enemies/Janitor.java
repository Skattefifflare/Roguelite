package game.enemies;
import java.util.List;

import game.GameObject;
import game.Player;
import graphics.Sprite;
import graphics.Texture;
import utils.Vector2D;

public final class Janitor extends Enemy{
    private Sprite  spriteIdle;
    private Sprite  spriteRun;
    private Sprite  spriteAttack;
    private Sprite  currentSprite;

    private GameObject target;
    private final double attackRadius = 30;

    private double attackCooldown = 1;
    private double cooldownTimer;
    private double attackTime = 0.4;
    private double attackTimer;
    private boolean damageDealt;

    public Janitor(Vector2D startpos){
        super(startpos, new Vector2D(3, 3), 100, 50);
        spriteIdle      = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 );
        spriteRun       = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        spriteAttack    = new Sprite("BIRDMANATTACK", 16, 16, 8, 0.05);
        currentSprite   = spriteIdle;
    }

    public void setTarget(GameObject target) {
        this.target = target;
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(currentSprite.getCurrentFrame());
    }

    @Override
    public void update(double delta){

        if (target == null) {
            currentSprite = spriteIdle;
            currentSprite.update(delta);
            return;
        }

        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        if (diff.getLength() > attackRadius){
            currentSprite = Sprite.play(delta, currentSprite, spriteRun);
            enemyMove(target, delta);

        }
        else if (diff.getLength() <= attackRadius && target instanceof Player player) {
            attack(player, 1, delta);
        }
        else {
            currentSprite = Sprite.play(delta, currentSprite, spriteIdle);
        }
    }

    private void attack(Player player, double damage, double delta){
        if (cooldownTimer >= attackCooldown) {
            damageDealt = false;
        }
        else {
            cooldownTimer += delta;
            currentSprite = Sprite.play(delta, currentSprite, spriteIdle);
            return;
        }

        currentSprite = Sprite.play(delta, currentSprite, spriteAttack);
        attackTimer += delta;
        if (attackTimer >= 0.3 && !damageDealt) {
            player.damage(1);
            damageDealt = true;
        }
        if (attackTimer >= attackTime){
            attackTimer = 0;
            cooldownTimer = 0;
        }
    }
}
