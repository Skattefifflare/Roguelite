package game.room;
import java.util.*;
import game.*;
import graphics.*;
import utils.*;
import java.util.concurrent.*;


final class RoomBackground extends GameObject {
    
    private static final int WALL_ROWS = 3;
    private final List<Texture> textures = new ArrayList<>();

    RoomBackground(int tileSize, int width, int height, int tier) {
        super(Vector2D.zero(), Vector2D.one());
        var floor  = ImageLoader.loadTexture("office/floors/floor"  + tier);
        var wall   = ImageLoader.loadTexture("office/walls/wall"    + tier);
        var window = ImageLoader.loadTexture("office/windows/window"+ tier);
        
        window.offset.y = 21;

        for (int x = 0; x < width; x++) {
            var w = new Texture(wall);
            w.offset.x = x * tileSize;
            textures.add(w);
            for (int y = 0; y < height; y++) {
                var f = new Texture(floor);
                f.offset.x = x * tileSize;
                f.offset.y = (y + WALL_ROWS) * tileSize;
                textures.add(f);
            }
        }
        for (int x : pickWindowSpots(width)) {
            var win = new Texture(window);
            win.offset.x = x * tileSize;
            textures.add(win);
        }
    }

    private int[] pickWindowSpots(int width){ //TODO: reuse for all wall decoration
        int[] wallSpots = new int[4];
        
        var candidates = new ArrayList<Integer>();
        int mid = width / 2;
        boolean even = width % 2 == 0;
        for (int x = 1; x < width-1; x++){
            if (x == mid || (even && x == mid - 1)) continue;
            candidates.add(x);
        }
        Collections.shuffle(candidates, ThreadLocalRandom.current());
        
        for (int i = 0; i < wallSpots.length; i++){
            wallSpots[i] = candidates.get(i);
        }
        return wallSpots;
    }

    @Override
    protected void queueTextures(List<Texture> out) { out.addAll(textures); }
}
