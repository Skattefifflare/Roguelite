package game.level;
import game.*;
import utils.*;
import java.util.List;
import graphics.*;
import physics.collision.CollisionSystem;
import java.util.*;
import game.enemies.*;

public class Room extends GameObject {
    private static final int TILE_SIZE = 32;
    private CollisionSystem cs;

    private Texture wall;
    private Texture floor;

    private ArrayList<Obstacle> obstacles;
    private ArrayList<Enemy>    enemies;
    private Player              player;

    public Room(){
         super(Vector2D.zero(), Vector2D.one());
         obstacles = new ArrayList<>();
         enemies = new ArrayList<>();

         wall = ImageLoader.loadTexture("wall");
         wall.scale = new Vector2D(4, 4);

         floor = ImageLoader.loadTexture("floor");
         floor.scale = new Vector2D(4, 4);
    }

    public void update(double delta){
        for (var enemy : enemies){enemy.update(delta);}

        for (var o : obstacles){
            cs.solidCollision(player, o);
            for (var e : enemies){
                cs.solidCollision(e, o);
            }
        }
    }

    public void addObstacle(Obstacle obstacle){
        obstacles.add(obstacle);
        addChild(obstacle);
    }
    public void addEnemy(EnemyTypes enemy, Vector2D spawnPos){
        try {
            var newEnemy = enemy.getType().getDeclaredConstructor(Vector2D.class).newInstance(spawnPos);
            newEnemy.setTarget(player);
            addChild(newEnemy);
            enemies.add(newEnemy);

           } catch (ReflectiveOperationException e) {
               throw new RuntimeException(e);
           }
    }
    public void spawnPlayer(Player player){
        this.player = player;
        this.player.position = new Vector2D(-30, 300);
        addChild(player);
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        for (int i = 0; i < 10; i++){
            var w = new Texture(wall);
            w.offset.x = i*w.image.getWidth()*w.scale.x;
             out.add(w);

             for (int j = 0; j < 10; j++){
                 var f = new Texture(floor);
                 f.offset = new Vector2D(
                    i*f.image.getWidth()*f.scale.x,
                    wall.image.getHeight()*wall.scale.y + j*f.image.getHeight()*f.scale.y
                 );
                 out.add(f);
             }
        }
    }

    public boolean roomFinished(){
        if (enemies.size() == 0) return true;
        return false;
    }

    private void queueNewObject(GameObject object){
        // not implemented
        // waiting list for objects to be added to scene on next update
    }
    private void dequeueObject(Object object){
        // todo: dequeue sort method for removing objects
    }
}
