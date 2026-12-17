package game.room;


import com.fasterxml.jackson.databind.ObjectMapper;
import game.enemies.EnemyTypes;
import java.io.*;
import java.util.Optional;

public final class RoomSequence {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private int index = 1;

    public Optional<Room> next() {
        String path = "/room" + index + ".json";
        
        try (InputStream in = RoomSequence.class.getResourceAsStream(path)) {
            if (in == null) return Optional.empty();
            RoomData data = MAPPER.readValue(in, RoomData.class);
            index++;
            return Optional.of(build(data, path));
        } catch (IOException e) {
            throw new UncheckedIOException(path, e);
        }
    }

    private Room build(RoomData data, String path) {
        Room room = new Room(data.width, data.height, data.tier);
        
        if (data.objects == null) return room;
        
        for (ObjectPlacement op : data.objects) {
            switch (op.type) {
                case "janitor" -> room.addEnemy(EnemyTypes.janitor, op.x, op.y);
                case "nerd"    -> room.addEnemy(EnemyTypes.nerd, op.x, op.y);
                case "desk"    -> room.addObstacle(Obstacles.desk, op.x, op.y);
                default -> System.err.println(path + ": unknown object type '" + op.type + "'");
            }
        }
        return room;
    }
}
