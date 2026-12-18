package game.room;
import utils.Vector2D;

public interface RoomContext {
    Vector2D playerCenter();
    void damagePlayer(double amount);
    boolean enemiesActive();                 // replaces setTarget/startEnemies and the player == null check
    // bullets(), mouseInRoom() as in the doc
}
