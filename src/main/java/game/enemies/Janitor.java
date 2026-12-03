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
        super(startpos, new Vector2D(3, 3), 200);
        idle_sprite = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 );
        run_sprite = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        currentSprite = idle_sprite;


    }
    public void setTarget(GameObject target){
        this.target = target;
    }


    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(currentSprite.getCurrentFrame());
    }

   private void move(Vector2D direction, double delta){
    position.x += direction.x * speed * delta;
    position.y += direction.y * speed * delta;
   }


    public void update(double delta) {
        if (this.target == null) {
            this.currentSprite = this.idle_sprite;
            this.currentSprite.update(delta);
            return;
        }

        Vector2D diff = new Vector2D(this.target.position.x - this.position.x, this.target.position.y - this.position.y);
        double distance = diff.getLength();

        if (distance > 20.0) {
            diff.normalize();
            this.setFacing(diff.x, diff.y);
            this.move(diff, delta);
            this.currentSprite = this.run_sprite;
        } else {
            this.currentSprite = this.idle_sprite;
        }

        if (distance <= this.attackRadius && this.target instanceof Player player) {
            player.takeDamage(1);
        }

        this.currentSprite.update(delta);
    }
}
