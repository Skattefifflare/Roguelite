package game;
import input.*;
import graphics.*;
import input.mouse.*;
import game.room.*;


public final class LevelHandler {
    private RenderHandler   rh;

    private Player player;
    private Hearts hearts;
    
    private Room room;
    private FadeToBlack lowTaperFade;


    private boolean started;
    private boolean entered;
    private boolean exited;
    private boolean won;

    public LevelHandler(RenderHandler rh){
        this.rh = rh;
        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());
        setKeyBinds();

        player = new Player();
        hearts = new Hearts(player);

        room = RoomParser.getNextRoom();
        room.spawnPlayer(player);
        
        rh.queue(room); // will I have to requeue room after reassigning a new room?
        rh.queue(hearts);
    }

    public void update(double delta){
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();

        
        if (!entered){enterRoom(delta);}
        else if (won && !exited){exitRoom(delta);}
        else {player.update(delta);}

        if (won &&)

        if (InputFacade.justpressed(KeyActions.skipLevel)){ //here would be the room.finished check instead
            won = true;      
            System.out.println("won");
            lowTaperFade.start(this::loadRoom);
        }
        
        room.update(delta);
    }

    private void loadRoom(){
        room = RoomParser.getNextRoom();
        room.spawnPlayer(player);        
    }
    
    private void enterRoom(double delta){
        if (player.position.x > 100){
            entered = true; 
            room.startEnemies();
            return;
        }
        player.forceMove(delta);
    }
    private void exitRoom(double delta){ 
        if (player.position.x > room.width){exited = true; System.out.println("exited");return;}
        player.forceMove(delta);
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
