package game.room;
import game.*;
import utils.*;
import java.util.List;
import graphics.*;
import physics.collision.CollisionSystem;
import java.util.*;
import game.enemies.*;
import game.projectile.*;


public class Room extends GameObject {
    private static final int TILE_SIZE = 32;
    private int width, height;
    
    private CollisionSystem cs;
    private RoomTextures rt;


    private ArrayList<Obstacle> obstacles;
    private ArrayList<Enemy>    enemies;
    private Player              player;

    private BulletPool pool;


    public Room(int width, int height, int tier){
        super(Vector2D.zero(), new Vector2D(3, 3));
        this.width = width;
        this.height = height;
        
        obstacles = new ArrayList<>();
        enemies = new ArrayList<>();

        rt = new RoomTextures(tier);


        position.x = (ScreenSize.getWidth() - (scale.x * TILE_SIZE * width)) / 2;
        position.y = (ScreenSize.getHeight() - (scale.y * TILE_SIZE * height)) / 2;


        pool = new BulletPool(100);
        for (var bullet : pool.getAvailalbe()){
            addChild(bullet);
        }

        /*
        var elevatorOffset = TILE_SIZE * width / 2 - elevator.image.getWidth()/2;

        elevator.offset.x = elevatorOffset;
        leftDoor.offset.x = elevatorOffset + 6;
        rightDoor.offset.x = elevatorOffset + 20;
        leftDoor.offset.y =rightDoor.offset.y = 17;
        rightDoor.scalePivot = new Vector2D(rightDoor.image.getWidth(), 0);

        window.offset.y =20;
        */  
    }
    
    public void spawnPlayer(Player player){
        this.player = player;
        this.player.position = new Vector2D(-TILE_SIZE, TILE_SIZE * 5);
        addChild(player);
        player.setScreenToLocal(this::toLocal);

        for (var enemy : enemies){
            enemy.setTarget(player);
        }
    }
    public Vector2D toLocal(Vector2D screen) {
        return new Vector2D(
            (screen.x - position.x) / scale.x,
            (screen.y - position.y) / scale.y
        );
    }
    
    public void addEnemy(EnemyTypes enemy, int x, int y){
        Vector2D spawn = new Vector2D(x * TILE_SIZE, y * TILE_SIZE);
        try {
            var newEnemy = enemy.getType().getDeclaredConstructor(Vector2D.class).newInstance(spawn);
            addChild(newEnemy);
            enemies.add(newEnemy);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(double delta){
        for (var enemy : enemies){enemy.update(delta);}

        for (var o : obstacles){
            cs.solidCollision(player, o);
            for (var e : enemies){
                cs.solidCollision(e, o);
            }
        }

        for (var bullet : pool.getActive()){
            bullet.update(delta);
        }
    }

    public void addObstacle(Obstacle obstacle){
        obstacles.add(obstacle);
        addChild(obstacle);
    }
    
    

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.addAll(drawRoom());

    }
    private List<Texture> drawRoom(){
        var roomTextures = new ArrayList<Texture>();

        for (int x = 0; x < width; x++){
            var w = new Texture(rt.wall);
            w.offset.x = x*TILE_SIZE;
            roomTextures.add(w);

            for (int y = 2; y < height; y++){ //start at 2 to account for the wall height
                var f = new Texture(rt.floor);
                f.offset.x =x*TILE_SIZE;
                f.offset.y = y*TILE_SIZE + TILE_SIZE/2;
                roomTextures.add(f);
            }
        }

        roomTextures.add(rt.window);
        return roomTextures;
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
