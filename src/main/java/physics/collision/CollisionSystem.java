package physics.collision;
import java.util.List;
import game.Entity;
import game.level.Obstacle;
import geometry.AABB;
import utils.Vector2D;


public class CollisionSystem {

    //TODO: move out into a real room implementation later
    public static final int TILE_SIZE = 32;

    private int [][] grid;

    public CollisionSystem(int[][] grid){
        this.grid = grid;
    }
    public void solidCollision(Entity entity, Obstacle obstacle){
        if (CollisionDetector.intersects(entity.getHitBox(), obstacle.getHitBox())){
            CollisionResolver.update(entity, obstacle.getHitBox());
        }
    }
     public void update(List<Entity> entities){
       for(Entity entity : entities){
            entityVsSolid(entity);
        }
    }

    private void entityVsSolid(Entity e){
        AABB box = e.getHitBox();

        //Uniform grid broaphase (maybe change to spatial hash later)
        int minX = (int)Math.floor(box.left() / TILE_SIZE);
        int minY = (int)Math.floor(box.top() / TILE_SIZE);

        int maxX = (int)Math.floor(box.right()  / TILE_SIZE);
        int maxY = (int)Math.floor(box.bottom() / TILE_SIZE);

        for (int y = minY; y <= maxY; y++){
            for(int x = minX; x <= maxX; x++){

                if(y < 0 || y >= grid.length ||
                    x < 0 || x >= grid[y].length) {
                        continue;
                }

                //Tiles for wall and obstacle
                if (grid[y][x] != 1) {
                    continue;
                }

                AABB tile  = new AABB(Vector2D.one(), x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

                if(CollisionDetector.intersects(e.getHitBox(),tile)){
                    CollisionResolver.update(e, tile);
                }
            }
        }
    }
}
