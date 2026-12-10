package game.level;
import java.util.List;

class Coordinate {
    public int x;
    public int y;
}

class ObjectPlacement {
    public String type;
    public Coordinate coord;
}

class RoomData {
    public int width;
    public int height;
    public List<ObjectPlacement> objects;
}
