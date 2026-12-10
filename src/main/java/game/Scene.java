package game;
import utils.*;
import input.InputHandler;
import graphics.RenderHandler;
import graphics.Renderable;
import input.KeyActions;
import game.enemies.*;
import input.mouse.*;
import physics.collision.CollisionSystem;
import game.effects.EffectQueries.*;
import game.effects.EffectQueries;
import game.effects.IQuerent;
import java.util.*;

import UiInterface.MainMenu;


public final class Scene {
    private RenderHandler   rh;
    private CollisionSystem cs;

    private ArrayList<Updateable>   updateables;
    private ArrayList<Renderable>   renderables;
    private ArrayList<Enemy>        enemies;
    private ArrayList<Entity>       entities;

    private Player player;


    public Scene(RenderHandler rh){
        this.rh = rh;
        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());
        cs = new CollisionSystem(TestGrid.TEST_GRID);

        updateables = new ArrayList<>();
        renderables = new ArrayList<>();
        enemies = new ArrayList<>();
        entities = new ArrayList<>();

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

        var menu = new MainMenu(new Vector2D(0, 0), () -> System.out.println("start"));
        sort(menu);
    }
    private void queueNewObject(GameObject object){
        // not implemented
        // waiting list for objects to be added to scene on next update
    }

    private void sort(Object object){
        if (object instanceof Updateable u) {updateables.add(u);}
        if (object instanceof Renderable r) {renderables.add(r); rh.queue(r); }
        if (object instanceof Enemy e) {enemies.add(e);}
        if (object instanceof IQuerent q) {q.receiveTheGreatWishGranter(this::grant); }
        if (object instanceof Entity e) {entities.add(e);}
    }

    private void dequeue(Object object){
        // todo: dequeue sort method for removing objects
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
}
