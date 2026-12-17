package game;

import game.room.Room;
import input.InputFacade;
import input.KeyActions;
import input.mouse.MouseButtons;
import input.mouse.MouseFacade;
import utils.Vector2D;

public class PlayerController {
    private final Player player;
    private Room room;

    public PlayerController(Player player) {
        this.player = player;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void update(double delta) {
        if (player == null || player.isDead()) {
            return;
        }

        Vector2D moveDir = readMoveDirection();
        player.moveInDirection(moveDir, delta);

        if (room != null && MouseFacade.clicked(MouseButtons.left)) {
            Vector2D localTarget = room.toLocal(MouseFacade.getMousePos());
            player.shootTowards(localTarget);
        }
    }

    private Vector2D readMoveDirection() {
        return new Vector2D(
                (InputFacade.pressed(KeyActions.moveRight) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveLeft) ? 1 : 0),
                (InputFacade.pressed(KeyActions.moveDown) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveUp) ? 1 : 0)
        );
    }
}