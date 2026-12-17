package game;
import game.room.FadeToBlack;
import game.room.Room;
import game.room.RoomParser;
import graphics.RenderHandler;
import input.InputHandler;
import input.KeyActions;
import input.mouse.MouseHandler;


public final class LevelHandler {
    private RenderHandler   rh;

    private Player player;
    private Hearts hearts;

    private Room room;
    private FadeToBlack fade;

    private enum RoomState {ENTERING, RUNNING, EXITING, LOADING}
    private RoomState currentState = RoomState.ENTERING;

    public LevelHandler(RenderHandler rh){
        this.rh = rh;
        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());
        setKeyBinds();

        player = new Player();
        hearts = new Hearts(player);

        room = RoomParser.getNextRoom();
        room.spawnPlayer(player);

        fade = new FadeToBlack(0.5);


        rh.queue(room); // will I have to requeue room after reassigning a new room?
        rh.queue(hearts);
        rh.queue(fade);
    }

    public void update(double delta){
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();

        switch (currentState){
            case ENTERING -> enterRoom(delta);
            case RUNNING -> {
                player.update(delta);
                if (room.completed()) currentState = RoomState.EXITING;
            }
            case EXITING -> {
                if (exitRoom(delta)){
                    currentState = RoomState.LOADING;
                    fade.start(this::loadRoom);
                }
            }
            case LOADING -> {}
        }

        room.update(delta);
        fade.update(delta);
    }


    private void loadRoom(){
        rh.dequeue(room);
        room = RoomParser.getNextRoom();
        room.spawnPlayer(player);
        rh.queueFirst(room);
        currentState = RoomState.ENTERING;
    }

    private void enterRoom(double delta){
        if (player.position.x > 32){
            currentState = RoomState.RUNNING;
            room.startCollision = true;
            room.startEnemies();
            return;
        }
        player.forceMove(delta);
    }
    private boolean exitRoom(double delta){
        if (player.position.x > room.width) return true;
        player.forceMove(delta);
        room.startCollision = false;
        return false;
    }

    private void setKeyBinds(){
        InputHandler.bindkey("A", KeyActions.moveLeft);
        InputHandler.bindkey("D", KeyActions.moveRight);
        InputHandler.bindkey("W", KeyActions.moveUp);
        InputHandler.bindkey("S", KeyActions.moveDown);
        InputHandler.bindkey("E", KeyActions.skipLevel);
    }


    //WIP code for granting effects capabilities. Move to the Room or something ig
    /*
    private void sort(Object object){
        if (object instanceof IQuerent q) {q.receiveTheGreatWishGranter(this::grant); }
    }

    private final Map<Class<?>, Object> providers = Map.of(
        EffectQueries.EnemyQuery.class, (EnemyQuery) () -> List.copyOf(enemies),
        EffectQueries.PlayerQuery.class, (PlayerQuery) () -> player,
        EffectQueries.SpawnQuery.class, (SpawnQuery) this::queueNewObject // will give an exception. Solve by queueing
    );

    private Map<Class<?>, Object> grant(Set<Class<?>> queries) {
        Map<Class<?>, Object> granted = new HashMap<>();
        for (Class<?> q : queries) {
            Object p = providers.get(q);
            if (p == null) throw new IllegalArgumentException("No provider for " + q);
            granted.put(q, p);
        }
        return granted;
    }
    */
}
