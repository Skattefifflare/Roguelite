package game.enemies;
import java.util.List;

import game.GameObject;
import graphics.Sprite;
import graphics.Texture;
import utils.Vector2D;

public class Nerd extends Enemy{
    private Sprite idle_sprite;
    private Sprite run_sprite;
    private Sprite currentSprite;

    public Nerd (Vector2D startpos){
        super(startpos, new Vector2D(3, 3), 200);
        idle_sprite = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 );
        run_sprite = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        currentSprite = idle_sprite;
    } 

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(currentSprite.getCurrentFrame());
    }
    @Override 
    protected void move(GameObject target, double delta) {  
        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);              
        diff.normalize();
        position.x -= diff.x * speed * delta;
        position.y -= diff.y * speed * delta;
        
        if (diff.x < 0){
            scale.x = -Math.abs(scale.x);
        }
        else if (diff.x > 0){
            scale.x = Math.abs(scale.x);
        }
   }
    @Override
    public void update(double delta){
       
        Vector2D diff = new Vector2D(target.position.x - position.x, target.position.y - position.y);
        if (diff.getLength() > 100)  {
            currentSprite = idle_sprite;
        }
        else {
           move(target, delta);
           currentSprite = run_sprite;

        }
         currentSprite.update(delta);
        }
    }

