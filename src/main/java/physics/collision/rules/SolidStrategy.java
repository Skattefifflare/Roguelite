package physics.collision.rules;

import java.util.List;

import game.Living;
import game.room.Obstacle;
import geometry.AABB;
import physics.collision.CollisionResolver;

//for living vs walls or desks and such
public class SolidStrategy implements CollisionStrategy{

    private final List<Living> living;
    private final List<Obstacle> obstacles;
    private final List<AABB> walls;


    public SolidStrategy(List<Living> living, List<Obstacle> obstacles, List<AABB> walls){ //TODO: figure out how to add Tiles should they just be obstacles? 
        this.living = living;
        this.obstacles = obstacles;
        this.walls = walls;
    }

    @Override
    public void apply(){
        for(Living l : living){
            hitObstacle(l);
            hitWall(l);
        }
    }

    //fix something for other tiles, need to kinda specify what is an obstacle what is a tile ?
    private void hitObstacle(Living l){
        for(Obstacle o : obstacles){
            if(l.getHitBox().intersect(o.getHitBox())){
                CollisionResolver.update(l, o.getHitBox()); 
            }
        }
    }

    //TODO: ugly hack slao them together
    private void hitWall(Living l){
        for (AABB wall: walls) {
            if (l.getHitBox().intersect(wall)) {
                CollisionResolver.update(l, wall);
            }
            
        }
    }
}

