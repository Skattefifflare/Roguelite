package physics.collision.rules;

import java.util.List;

import game.Living;
import game.room.Obstacle;
import physics.collision.CollisionResolver;

//for living vs walls or desks and such
public class SolidStrategy implements CollisionStrategy{

    private final List<Living> living;
    private final List<Obstacle> obstacles;

    public SolidStrategy(List<Living> living, List<Obstacle> obstacles){ //TODO: figure out how to add Tiles should they just be obstacles? 
        this.living = living;
        this.obstacles = obstacles;
    }

    @Override
    public void apply(){
        for(Living l : living){
            hitObstacle(l);
        }
    }

    //fix something for other tiles, need to kinda specify what is an obstacle what is a tile ?
    private void hitObstacle(Living l){
        for(Obstacle o : obstacles){
            if(l.getHitBox().intersect(o.getHitBox())){
                CollisionResolver.update(l, o.getHitBox()); //TODO: fix this thing, we basically need to be able to guarantee aabb vs aabb intersection, for living and Obstacles, apparently they are Eentities aaaaaahh
            }
        }
    }
}

