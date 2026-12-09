package game;
import utils.*;
import java.util.List;
import graphics.*;
import java.util.*;


public class Room extends GameObject {
    private int[][] grid;
    private Map<Entity, Vector2D> obstacles;
    private static final int TILE_SIZE = 32;


    public Room(){
        super(Vector2D.zero(), Vector2D.one());
    }

    @Override
    protected final void queueTextures(List<Texture> out) {

    }
}
