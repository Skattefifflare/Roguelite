package game.objects;
import game.shooting.Team;
import utils.Vector2D;
import graphics.Sprite;
import input.keyboard.InputFacade;
import input.keyboard.KeyActions;


public class Player extends Living {
    private Sprite idle;
    private Sprite running;
    private String currentSprite;

    private double speed = 50;


    public Player(Vector2D position){
        super(position, Team.PLAYER, 3);
        
        idle = new Sprite("resources/images/playerIdle.png", 32, 4, 0.05);
        running = new Sprite("resources/images/playerIdle.png", 32, 8, 0.05);

        addTexture("idle", idle);
        currentSprite = "idle";
    }


    public void update(double delta){
        var direction = getDirection();

        if (direction.x() < 0){
            textures.get(currentSprite).horizontalFlip = true;
        }
        else if (direction.x() > 0){
            textures.get(currentSprite).horizontalFlip = false;
        }

        if (direction.getLength() > 0){
            position = position.add(direction.multiplied(speed*delta));
        }
    }

    private Vector2D getDirection(){
        Vector2D direction = new Vector2D(
            (InputFacade.pressed(KeyActions.moveRight) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveLeft) ? 1 : 0),
            (InputFacade.pressed(KeyActions.moveDown) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveUp) ? 1 : 0)
        );
        return direction.normalized();
    }
}
