package physics.collision;
import java.util.List;

import physics.collision.rules.CollisionStrategy;

/**
 * Loops through collision strategies registered
 * 
 * 
 * @author Jonathan Gustafsson
 */

public class CollisionSystem {
    private final List<CollisionStrategy> strategies;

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
}
