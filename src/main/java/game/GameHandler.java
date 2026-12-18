package game;
import graphics.RenderHandler;
import input.keyboard.InputHandler;
import input.keyboard.KeyActions;
import game.room.*;

/**
 * this is the outermost layer of the game logic where changes are allowed. 
 * switching between parts of the
 * program, like menu and game, happens here.
 */
public class GameHandler {
    private RenderHandler renderHandler;

    private RoomHandler roomHandler;

    public enum GameState{MAIN_MENU, IN_GAME, PAUSE, GAME_OVER}
    private GameState currentState = GameState.MAIN_MENU;
    public void changeState(GameState newState){currentState = newState;}

    RoomBackground bg;

    
    public GameHandler(RenderHandler renderHandler){
        this.renderHandler = renderHandler;
        setKeyBinds();

        bg = new RoomBackground(32, 12, 6, 2);
        renderHandler.queue(bg);
    }

    


    public void update(double delta){
        switch (currentState){
            
        }
    }




    private void setKeyBinds() {
        InputHandler.bindkey("A", KeyActions.moveLeft);
        InputHandler.bindkey("D", KeyActions.moveRight);
        InputHandler.bindkey("W", KeyActions.moveUp);
        InputHandler.bindkey("S", KeyActions.moveDown);
        InputHandler.bindkey("E", KeyActions.skipLevel);
    }
}
