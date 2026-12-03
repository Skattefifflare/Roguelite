package game;
import graphics.Hearts;
import utils.*;
import input.InputHandler;
import graphics.RenderHandler;
import input.KeyActions;
import game.enemies.*;
import input.mouse.*;
import physics.collision.CollisionSystem;
import game.effects.EffectQueries.*;
import game.effects.EffectQueries;
import game.effects.IQuerent;
import java.util.*;
public final class Scene {
    private RenderHandler rh;

    private ArrayList<Updateable> updateables;
    private ArrayList<Renderable> renderables;
    private ArrayList<Enemy> enemies;
    private ArrayList<Entity> entities;
    CollisionSystem cs;

    private static final int[][] TEST_GRID = {
    {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
    {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}

};


    private Player player;


    public Scene(RenderHandler rh){

        this.rh = rh;

        updateables = new ArrayList<>();
        renderables = new ArrayList<>();
        enemies = new ArrayList<>();
        entities = new ArrayList<>();
        cs = new CollisionSystem(TEST_GRID);

        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());

        setKeyBinds();
        createObjects();
    }
    public void update(double delta){
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();

        for (var u : updateables){
            u.update(delta);
        }
        cs.update(entities);



    }

    private void setKeyBinds(){
        InputHandler.bindkey("A", KeyActions.moveLeft);
        InputHandler.bindkey("D", KeyActions.moveRight);
        InputHandler.bindkey("W", KeyActions.moveUp);
        InputHandler.bindkey("S", KeyActions.moveDown);
    }

    private void createObjects(){
        player = new Player();
        sort(player);

        var nerd = new Nerd(new Vector2D( 350, 150));
        nerd.setTarget(player);
        sort(nerd);


        for (var i=0; i < 1; i++){
            var janitor = new Janitor(new Vector2D(300+ i*50, 300));
            janitor.setTarget(player);
            sort(janitor);
        }
        Hearts hearts = new Hearts(player);
        sort(hearts);
    }
    private void queueNewObject(GameObject object){
        // not implemented
    }

    private void sort(Object object){
        if (object instanceof Updateable u) {updateables.add(u);}
        if (object instanceof Renderable r) {renderables.add(r); rh.queue(r); }
        if (object instanceof Enemy e) {enemies.add(e); rh.queue(e.healthbar);}
        if (object instanceof IQuerent q) {q.receiveTheGreatWishGranter(this::grant); }
        if (object instanceof Entity e) {entities.add(e);}

    }
    // todo: dequeue sort method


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

}
