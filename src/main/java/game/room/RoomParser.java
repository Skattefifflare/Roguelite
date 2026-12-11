package game.room;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import javax.xml.crypto.Data;
import game.enemies.*;
import graphics.*;

public class RoomParser{
    private static int roomIndex = 1;
    
    public static Room getNextRoom() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            RoomData data = mapper.readValue(
                new File("src/main/resources/room"+roomIndex+".json"),
                RoomData.class
            );
            Room room = new Room(data.width, data.height, data.tier);
            for (ObjectPlacement op : data.objects){
                switch (op.type){
                    case "janitor":
                        room.addEnemy(EnemyTypes.janitor, op.x, op.y);
                        break;
                    case "nerd":
                        room.addEnemy(EnemyTypes.nerd, op.x, op.y);
                        break;
                    case "desk":
                        room.addObstacle(Obstacles.desk, op.x, op.y);
                    default:
                        System.out.println("invalid type name in json file");
                }
            }
            return room;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
