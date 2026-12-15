package game.room;
import java.util.ArrayList;
import java.util.List;

import game.GameObject;
import game.Living;
import game.Player;
import game.enemies.Enemy;
import game.enemies.EnemyTypes;
import game.projectile.BulletPool;
import graphics.Texture;
import physics.collision.CollisionSystem;
import physics.collision.rules.BulletStrategy;
import physics.collision.rules.SolidStrategy;
import utils.ScreenSize;
import utils.Vector2D;


public class Room extends GameObject {
    private static final int TILE_SIZE = 32;
    private int width, height, tier;
    
    private CollisionSystem cs;
    private RoomTextures rt;


    private ArrayList<Obstacle> obstacles;
    private ArrayList<Enemy>    enemies;
    private Player              player;
    private final List<Living> living;

    private BulletPool pool;


    public Room(int width, int height, int tier){
        super(Vector2D.zero(), new Vector2D(3, 3));
        this.width = width;
        this.height = height;
        this.tier = tier;
        
        obstacles = new ArrayList<>();
        enemies = new ArrayList<>();
        living = new ArrayList();

        rt = new RoomTextures(TILE_SIZE, width, height, tier);

        position.x = (ScreenSize.getWidth() - (scale.x * TILE_SIZE * width)) / 2;
        position.y = (ScreenSize.getHeight() - (scale.y * TILE_SIZE * (height+3))) / 2;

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
        initCollisionSystem(player);
    }

    private void initCollisionSystem(Player player){
        living.add(this.player);

        cs = new CollisionSystem(List.of(
            new BulletStrategy(pool.getActive(), living, obstacles),
            new SolidStrategy(living, obstacles)
        )); 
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
            //TODO: ugly hack fix
            living.add(newEnemy);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    public void addObstacle(Obstacles obstacle, int x, int y){
        Obstacle o = ObstacleFactory.newDesk(
            tier, 
            new Vector2D(x*TILE_SIZE, (y+2)*TILE_SIZE),
            1 //TODO:bad idea
        );
        obstacles.add(o);
        addChild(o);
    }

    

    public void update(double delta){
        for (var enemy : enemies){enemy.update(delta);}

        /*
        for (var o : obstacles){
            CollisionSystem.solidCollision(player, o);
            for (var e : enemies){
                CollisionSystem.solidCollision(e, o);
            }
        }
        */


        for(var bullet : pool.getActive()){
        bullet.update(delta);
        System.out.println(BulletPool.getActiveCount());
        System.out.println(BulletPool.getAvailableCount());

        

       }

        cs.update();

        /* 
        for (var bullet : new ArrayList<>(pool.getActive())){
            bullet.update(delta);
            for (var e : enemies) {
                cs.BulletCollision(bullet, e);
            }
        }
        */
    }


    

    @Override
    protected final void queueTextures(List<Texture> out) {
        out.addAll(rt.getRoomTextures(TILE_SIZE, width, height));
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
