package game.room;

import geometry.AABB;
import graphics.ImageLoader;
import utils.Vector2D;

public class ObstacleFactory{

    public static Obstacle newDesk(int tier, Vector2D position, int scale){
        var texture =ImageLoader.loadTexture("office/desks/desk"+tier);
        
        return new Obstacle(
            texture, 
            position, 
            Vector2D.one(), 
            new AABB(Vector2D.one(),position, 48, 3, new Vector2D(0,12))
        );
    }
}

enum Obstacles{
    desk, plant
}
