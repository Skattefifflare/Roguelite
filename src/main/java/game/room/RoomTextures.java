package game.room;
import graphics.*;

public class RoomTextures{
    public Texture floor;
    public Texture wall;
    public Texture window;

    

    public RoomTextures(int tier){
        floor = ImageLoader.loadTexture("office/floors/floor"+tier);
        wall = ImageLoader.loadTexture("office/walls/wall"+tier);
        window = ImageLoader.loadTexture("office/windows/window"+tier);
    }
    
}
