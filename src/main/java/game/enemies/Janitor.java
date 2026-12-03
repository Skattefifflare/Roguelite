package game.enemies;
import java.util.List;

import game.GameObject;
import game.Player;
import graphics.Sprite;
import graphics.Texture;
import utils.Vector2D;

public final class Janitor extends Enemy{
    private Sprite idle_sprite;
    private Sprite run_sprite;
    private Sprite currentSprite;

    private GameObject target;
    private final double attackRadius = 30;

    public Janitor(Vector2D startpos){
        super(startpos, new Vector2D(3, 3), 100, 50);
        idle_sprite = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 );
        run_sprite = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        currentSprite = idle_sprite;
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

        if (this.target == null) {
            this.currentSprite = this.idle_sprite;
            this.currentSprite.update(delta);
            return;
        }

        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        if (diff.getLength() > 20){
            enemyMove(target, delta);
            currentSprite = run_sprite;
        }
        else {
            currentSprite = idle_sprite;
        }

        if (diff.getLength() <= this.attackRadius && this.target instanceof Player player) {
            player.takeDamage(1);
        }
        currentSprite.update(delta);

        healthbar.update(position, hp);
    }
}
