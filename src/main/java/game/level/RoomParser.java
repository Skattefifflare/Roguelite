package game.level;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import javax.xml.crypto.Data;
import game.enemies.*;

public class RoomParser{

    static Room readTheRoom() {
        ObjectMapper mapper = new ObjectMapper();

        RoomData data;
        try {
            data = mapper.readValue(
                new File("room1.json"),
                RoomData.class
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
        Room room = new Room(data.width, data.height);
        for (ObjectPlacement op : data.objects){
            switch (op.type){
                case "janitor":
                    room.addEnemy(EnemyTypes.janitor, op.coord);
                    break;
                case "nerd":
                    room.addEnemy(EnemyTypes.nerd, op.coord);
                    break;
                default:
                    System.out.println("invalid type name in json file");
            }
        }



    }

}
