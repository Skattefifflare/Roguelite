package physics.collision;
import java.util.List;

import physics.collision.rules.CollisionStrategy;


public class CollisionSystem {

    private final List<CollisionStrategy> strategies;
    //TODO: Refactor this system to work better with abstraction and different behaviour

    // Suggested structure visitor Class for choosing type of collision. 
    // Resolver class for holding resole logic
    // This class for computing and looping

    //tile vs living for game collision, should be the same for obstacles and walls i think
    //we also want to detect living vs bullet if shot you know
    //we additionally want to be able to check if player collides with a trigger zone for elevator and pickups etc
    //we want it to check on grid, for tiles so we can use a good broadphase
    //public static final int TILE_SIZE = 32;

    //private int [][] grid;

    public CollisionSystem( List<CollisionStrategy> strategies){
        //this.grid = grid;
        //int[][] grid,
        this.strategies = strategies;
    }
     public void update(){
        for(CollisionStrategy strategy : strategies){
            strategy.apply(); //iterates all strategies
        }
    }

   /*  //some kind of broadphase, make better 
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
        */
}
