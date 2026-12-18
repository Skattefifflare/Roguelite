package game.room;
import java.util.List;


class ObjectPlacement {
    public String type;
    public int x;
    public int y;
}

class RoomData {
    public int width;
    public int height;
    public int tier;
    public List<ObjectPlacement> objects;
}


record RoomData(
    int width,
    int height,
    int tier,
    ){

}
