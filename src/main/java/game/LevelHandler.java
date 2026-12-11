package game;
import input.*;
import graphics.*;
import input.mouse.*;
import game.room.*;


public final class LevelHandler {
    private RenderHandler   rh;

    private Player player;
    private Hearts hearts;
    
    private Room room1;

    //private MainMenu menu;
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

        room1 = RoomParser.getNextRoom();
        room1.spawnPlayer(player);
        
        
        rh.queue(room1);
        rh.queue(hearts);
        
        //menu = new MainMenu(new Vector2D(0, 0), () -> System.out.println("start"));
        //rh.queue(menu);
    }

    public void update(double delta){
        if (!entered){enterRoom(delta);}

        else {player.update(delta);}
        
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();
        
        room1.update(delta);
    }
    
    private void enterRoom(double delta){
        if (player.position.x > 50){entered = true; return;}
        player.forceMove(delta);
    }
    private void exitRoom(double delta){
        int roomWidth = 1; // TODO: add real room size 
        if (player.position.x > roomWidth){exited = true; return;}
        player.forceMove(delta);
    }

    private void setKeyBinds(){
        InputHandler.bindkey("A", KeyActions.moveLeft);
        InputHandler.bindkey("D", KeyActions.moveRight);
        InputHandler.bindkey("W", KeyActions.moveUp);
        InputHandler.bindkey("S", KeyActions.moveDown);
    }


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
