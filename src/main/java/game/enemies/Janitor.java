package game.enemies;
import java.util.List;
import graphics.Sprite;
import graphics.Texture;
import utils.Vector2D;

public final class Janitor extends Enemy{
    private Sprite idle_sprite;
    private Sprite run_sprite;
    private Sprite currentSprite;


    public Janitor(Vector2D startpos){
        super(startpos, new Vector2D(10, 10), 100, 50);
        idle_sprite = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 );
        run_sprite = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        currentSprite = idle_sprite;
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(currentSprite.getCurrentFrame());
    }

    @Override
    public void update(double delta){
        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        if (diff.getLength() > 20){
            enemyMove(target, delta);
            currentSprite = run_sprite;
        }
        else {
            currentSprite = idle_sprite;
        }
        currentSprite.update(delta);

        healthbar.update(position, hp);
    }
}
