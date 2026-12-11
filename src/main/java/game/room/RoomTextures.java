package game.room;
import graphics.*;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.*;
import java.util.Collections;

public class RoomTextures{
    public Texture floor;
    public Texture wall;
    public Texture window;

    
    private int[] wallSpots;
    
    int tileSize;
    int width; 
    int height;

    public RoomTextures(int tileSize, int width, int height, int tier){
        floor = ImageLoader.loadTexture("office/floors/floor"+tier);
        wall = ImageLoader.loadTexture("office/walls/wall"+tier);
        window = ImageLoader.loadTexture("office/windows/window"+tier);
        window.offset.y = 21;

        this.tileSize = tileSize;
        this.width = width;
        this.height = height;

        wallSpots = new int[4];
        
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
    }

    public List<Texture> getRoomTextures(int tileSize, int width, int height){
        var roomTextures = new ArrayList<Texture>();

        for (int x = 0; x < width; x++){
            var w = new Texture(wall);
            w.offset.x = x*tileSize;
            roomTextures.add(w);

            for (int y = 0; y < height; y++){
                var f = new Texture(floor);
                f.offset.x =x*tileSize;
                f.offset.y = (y+3)*tileSize;
                roomTextures.add(f);
            }
        }

        for (int i : wallSpots){
            var win = new Texture(window);
            win.offset.x = i*tileSize;
            roomTextures.add(win);
        }
        return roomTextures;
    }
}
