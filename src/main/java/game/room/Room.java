package game.room;
import java.util.ArrayList;
import java.util.List;

import game.objects.GameObject;
import game.objects.Living;
import game.objects.Player;
import game.objects.enemies.Enemy;
import game.objects.enemies.EnemyTypes;
import utils.Vector2D;
import input.keyboard.*;


public class Room extends GameObject {  
    private static final int TILE_SIZE = 32;
    
    //public final double width, height; //TODO: use the background texture size instead

    private RoomBackground background;

    private RoomContext context;

    public enum RoomState {ENTERING, ACTIVE, CLEARED, EXITED}


    public boolean startCollision; //TODO: why do we have both?
    private boolean ToggleCollision; 

    //private ArrayList<Obstacle> obstacles;
    private ArrayList<Enemy>    enemies;
    private Player              player;
    private final List<Living>  living;

    /*
    private List <AABB> setWalls(){
        
        return List.of(
            new AABB(Vector2D.one(),Vector2D.zero(), width + TILE_SIZE, TILE_SIZE, new Vector2D(-TILE_SIZE,TILE_SIZE)), //TOP
            new AABB(Vector2D.one(),Vector2D.zero() ,TILE_SIZE, height + TILE_SIZE,new Vector2D(-TILE_SIZE,0)), //LEFT
            new AABB(Vector2D.one(),Vector2D.zero(), TILE_SIZE, height + TILE_SIZE, new Vector2D(width,0)), //RIGHT
            new AABB(Vector2D.one(),Vector2D.zero(), width + TILE_SIZE, TILE_SIZE, new Vector2D(0,height + TILE_SIZE))//BOT
        );
    }
    */

    //private BulletPool pool;


    public Room(){
        super(Vector2D.zero());

        
        //obstacles = new ArrayList<>();
        enemies = new ArrayList<>();
        living = new ArrayList();

        background = new RoomBackground(TILE_SIZE, 8, 8, 2);
        addChild(background);

        //position.x = (ScreenSize.getWidth() - (scale.x * TILE_SIZE * tiles_x)) / 2;
        //position.y = (ScreenSize.getHeight() - (scale.y * TILE_SIZE * (tiles_y+3))) / 2;

        //pool = new BulletPool(100);
        //for (var bullet : pool.getAvailalbe()){
        //    addChild(bullet);
        //}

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
        initCollisionSystem(player);
    }

    private void initCollisionSystem(Player player){
        //living.add(this.player);

        //cs = new CollisionSystem(List.of(
        //    new BulletStrategy(pool.getActive(), living, obstacles, setWalls()),
        //    new SolidStrategy(living, obstacles,setWalls())
        //));
    }

    public void addEnemy(EnemyTypes enemy, int x, int y){
        Vector2D spawn = new Vector2D(x * TILE_SIZE, y * TILE_SIZE);
        try {
            var newEnemy = enemy.getType().getDeclaredConstructor(Vector2D.class).newInstance(spawn);
            addChild(newEnemy);
            enemies.add(newEnemy);
            living.add(newEnemy);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(double delta){
        /*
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
        */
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
