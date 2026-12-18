package game.room;
import java.util.*;
import game.*;
import graphics.*;
import utils.*;
import java.util.concurrent.*;
import game.objects.GameObject;
import java.awt.image.*;
import graphics.ImageLoader;


public final class RoomBackground extends GameObject {
    
    private static final int WALL_ROWS = 3;

    RoomBackground(int tileSize, int width, int height, int tier) {
        super(Vector2D.zero());
        
        var floor  = ImageLoader.loadImage("office/floors/floor"   + tier + ".png");
        var wall   = ImageLoader.loadImage("office/walls/wall"     + tier + ".png");
        var window = ImageLoader.loadImage("office/windows/window" + tier + ".png");

        var background = new BufferedImage(
            width * tileSize, 
            (height + WALL_ROWS) * tileSize,
            BufferedImage.TYPE_INT_ARGB
        );
        var graphics = background.createGraphics();

        for (int x = 0; x < width; x++){
            graphics.drawImage(wall, x*tileSize, 0, null);
            for (int y = 0; y < height; y++){
                 graphics.drawImage(floor, x * tileSize, (y + WALL_ROWS) * tileSize, null);
            }    
        }

        addTexture("background", new Texture(background));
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
}
