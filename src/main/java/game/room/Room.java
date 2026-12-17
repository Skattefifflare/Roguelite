package game.room;
import java.util.ArrayList;
import java.util.List;

import game.GameObject;
import game.Living;
import game.Player;
import game.enemies.Enemy;
import game.enemies.EnemyTypes;
import game.projectile.BulletPool;
import geometry.AABB;
import graphics.Texture;
import input.InputFacade;
import input.KeyActions;
import physics.collision.CollisionSystem;
import physics.collision.rules.BulletStrategy;
import physics.collision.rules.SolidStrategy;
import utils.ScreenSize;
import utils.Vector2D;


public class Room extends GameObject {
    private static final int TILE_SIZE = 32;
    private int tiles_x, tiles_y, tier;
    public final double width, height;
    public boolean startCollision = false;

    private CollisionSystem cs;
    private RoomBackground background;


    private boolean ToggleCollision = false; 

    private ArrayList<Obstacle> obstacles;
    private ArrayList<Enemy>    enemies;
    private Player              player;
    private final List<Living>  living;
    private List <AABB> setWalls(){
        
        return List.of(
            new AABB(Vector2D.one(),Vector2D.zero(), width + TILE_SIZE, TILE_SIZE, new Vector2D(-TILE_SIZE,TILE_SIZE)), //TOP
            new AABB(Vector2D.one(),Vector2D.zero() ,TILE_SIZE, height + TILE_SIZE,new Vector2D(-TILE_SIZE,0)), //LEFT
            new AABB(Vector2D.one(),Vector2D.zero(), TILE_SIZE, height + TILE_SIZE, new Vector2D(width,0)), //RIGHT
            new AABB(Vector2D.one(),Vector2D.zero(), width + TILE_SIZE, TILE_SIZE, new Vector2D(0,height + TILE_SIZE))//BOT
        );
    }

    private BulletPool pool;


    public Room(int tiles_x, int tiles_y, int tier){
        super(Vector2D.zero(), new Vector2D(3, 3));
        this.tiles_x = tiles_x;
        this.tiles_y = tiles_y;
        this.tier = tier;



        width  = tiles_x * TILE_SIZE;
        height = (tiles_y+2) * TILE_SIZE; //magic number to account for wall height

        obstacles = new ArrayList<>();
        enemies = new ArrayList<>();
        living = new ArrayList();

        background = new RoomBackground(TILE_SIZE, tiles_x, tiles_y, tier);
        addChild(background);

        position.x = (ScreenSize.getWidth() - (scale.x * TILE_SIZE * tiles_x)) / 2;
        position.y = (ScreenSize.getHeight() - (scale.y * TILE_SIZE * (tiles_y+3))) / 2;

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
        initCollisionSystem(player);
    }
    public void startEnemies(){
        for (var enemy : enemies){
            enemy.setTarget(player);
        }
    }

    private void initCollisionSystem(Player player){
        living.add(this.player);

        cs = new CollisionSystem(List.of(
            new BulletStrategy(pool.getActive(), living, obstacles, setWalls()),
            new SolidStrategy(living, obstacles,setWalls())
        ));
    }

    public Vector2D toLocal(Vector2D screenPos) {
        return new Vector2D(
            (screenPos.x - position.x) / scale.x,
            (screenPos.y - position.y) / scale.y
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
        for (var it = enemies.iterator(); it.hasNext();) {
                var enemy = it.next();
                enemy.update(delta);
                if (enemy.getHp() <= 0){
                    it.remove();
                    living.remove(enemy);
                    removeChild(enemy);
                }
            }

        for(var bullet : pool.getActive()){
        bullet.update(delta);
        System.out.println(BulletPool.getActiveCount());
        System.out.println(BulletPool.getAvailableCount());
       }

       if(startCollision) cs.update();
    }




    @Override
    protected final void queueTextures(List<Texture> out) {
    }

    public boolean completed(){
        if (InputFacade.justpressed(KeyActions.skipLevel)) return true; // hack for testing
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
