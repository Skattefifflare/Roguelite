package game;
import input.*;
import graphics.*;
import input.mouse.*;
import game.level.*;


public final class LevelHandler {
    private RenderHandler   rh;

    private Player player;
    private Hearts hearts;
    private Room room1;

    public LevelHandler(RenderHandler rh){
        this.rh = rh;
        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());
        setKeyBinds();

        player = new Player();
        hearts = new Hearts(player);

        room1 = new Room();
        room1.spawnPlayer(player);
    }

    public void update(double delta){
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();

        room1.update(delta);
        rh.queue(room1);
        rh.queue(hearts);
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
