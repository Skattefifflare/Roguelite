package game.room;
import java.util.List;


record ObjectPlacement(
    String type,
    int x,
    int y
){}

record RoomData(
    int width,
    int height,
    int tier,
    List<ObjectPlacement> objects
){}
