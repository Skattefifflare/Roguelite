package game;

import input.*;
import input.mouse.*;
import graphics.*;
import game.room.*;

public final class LevelHandler {
    private static final int MAX_ROOMS = 4;

    private final RenderHandler rh;
    private final Runnable onMainMenu;

    private Player player;
    private PlayerController playerController;
    private Hearts hearts;
    private GameOverMenu gameOverMenu;

    private Room room;
    private FadeToBlack fade;
    private int roomsCleared = 0;

    private enum RoomState { INACTIVE, ENTERING, RUNNING, EXITING, LOADING, GAME_OVER }
    private RoomState currentState = RoomState.INACTIVE;

    public LevelHandler(RenderHandler rh, Runnable onMainMenu) {
        this.rh = rh;
        this.onMainMenu = onMainMenu;

        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());
        setKeyBinds();

        gameOverMenu = new GameOverMenu();
        rh.queue(gameOverMenu);
    }

    public void startNewRun() {
        gameOverMenu.setVisible(false);
        clearActiveGameObjects();

        roomsCleared = 0;
        RoomParser.reset();

        player = new Player();
        playerController = new PlayerController(player);
        hearts = new Hearts(player);

        room = RoomParser.getNextRoom();
        if (room == null) {
            returnToMainMenu();
            return;
        }

        playerController.setRoom(room);
        room.spawnPlayer(player);
        fade = new FadeToBlack(0.5);

        rh.queue(room);
        rh.queue(hearts);
        rh.queue(fade);
        
        currentState = RoomState.ENTERING;
    }


    public void update(double delta) {

        bringMenuToFront();

        if (currentState == RoomState.INACTIVE) {
            return;
        }

        if (currentState != RoomState.GAME_OVER && player != null && player.isDead()) {
            currentState = RoomState.GAME_OVER;
            gameOverMenu.setVisible(true);
            bringMenuToFront();
        }

        switch (currentState) {
            case INACTIVE -> {}
            case ENTERING -> enterRoom(delta);
            case RUNNING -> {
                player.update(delta);
                if (playerController != null) {
                    playerController.update(delta);
                }
                if (room != null && room.completed()) {
                    roomsCleared++;
                    currentState = RoomState.EXITING;
                }
            }
            case EXITING -> {
                if (exitRoom(delta)) {
                    if (roomsCleared >= MAX_ROOMS) {
                        returnToMainMenu();
                    } else {
                        currentState = RoomState.LOADING;
                        fade.start(this::loadRoom);
                    }
                }
            }
            case LOADING -> {
                // Väntar på att fade.start(...) ska trigga loadRoom()
            }
            case GAME_OVER -> {
                if (gameOverMenu.restartClicked()) {
                    returnToMainMenu();
                }
            }
        }

        if (currentState != RoomState.GAME_OVER && currentState != RoomState.INACTIVE && room != null) {
            room.update(delta);
        }

        if (fade != null) {
            fade.update(delta);
        }
    }

    private void loadRoom() {
        if (room != null) {
            rh.dequeue(room);
        }

        Room nextRoom = RoomParser.getNextRoom();
        if (nextRoom == null || roomsCleared > MAX_ROOMS) {
            returnToMainMenu();
            return;
        }

        room = nextRoom;
        if (playerController != null) {
            playerController.setRoom(room);
        }
        room.spawnPlayer(player);
        rh.queueFirst(room);

        bringMenuToFront();
        currentState = RoomState.ENTERING;
    }

    private void returnToMainMenu() {
        gameOverMenu.setVisible(false);
        clearActiveGameObjects();
        currentState = RoomState.INACTIVE;

        if (onMainMenu != null) {
            onMainMenu.run();
        }
    }

    private void clearActiveGameObjects() {
        if (room != null) {
            rh.dequeue(room);
            room = null;
        }
        if (hearts != null) {
            rh.dequeue(hearts);
            hearts = null;
        }
        if (fade != null) {
            rh.dequeue(fade);
            fade = null;
        }
        playerController = null;
    }

    private void bringMenuToFront() {
        rh.dequeue(gameOverMenu);
        rh.queue(gameOverMenu);
    }

    private void enterRoom(double delta) {
        if (player.position.x > 32) {
            currentState = RoomState.RUNNING;
            room.startEnemies();
            return;
        }
        player.forceMove(delta);
    }

    private boolean exitRoom(double delta) {
        if (player.position.x > room.width) {
            return true;
        }
        player.forceMove(delta);
        return false;
    }

    private void setKeyBinds() {
        InputHandler.bindkey("A", KeyActions.moveLeft);
        InputHandler.bindkey("D", KeyActions.moveRight);
        InputHandler.bindkey("W", KeyActions.moveUp);
        InputHandler.bindkey("S", KeyActions.moveDown);
        InputHandler.bindkey("E", KeyActions.skipLevel);
    }
}