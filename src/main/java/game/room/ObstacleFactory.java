package game.room;

import graphics.ImageLoader;
import utils.Vector2D;
import geometry.*;

public class ObstacleFactory{


    public static Obstacle newDesk(int tier, Vector2D position, int scale){
        var texture =ImageLoader.loadTexture("office/desks/desk"+tier);
        
        return new Obstacle(
            texture, 
            position, 
            Vector2D.one(), 
            new AABB(Vector2D.one(), position, 48*scale, 28*scale)
        );
    }
}

enum Obstacles{
    desk, plant
}
