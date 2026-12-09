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
    }

    public void update(double delta){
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
    public void spawnPlayer(Player player){
        this.player = player;
        addChild(player);
    }
    @Override
    protected final void queueTextures(List<Texture> out) {

    }
}
