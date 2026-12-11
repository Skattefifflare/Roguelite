package physics.collision;
//simple data record for matching pairs for collision resolving

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import game.GameObject;

record Pair(Class<?> first, Class<?> second) {}

public class CollisionRules {
    private final Map<Pair, BiConsumer<GameObject, GameObject>> rules = new HashMap<>();


    <A extends GameObject, B extends GameObject> void on(Class<A> a, Class<B> b, BiConsumer<A, B> rule){
        rules.put(new Pair(a,b),(x,y) -> rule.accept(a.cast(x), b.cast(y)));
    }
    
    void resolve(GameObject x, GameObject y){
        for (var entry : rules.entrySet()){
            var pair = entry.getKey();

            if (pair.first().isInstance(x) && 
                pair.second().isInstance(y)) {
                entry.getValue().accept(x, y);
                return;
            }

            if (pair.first().isInstance(y) && 
                pair.second().isInstance(x)) {
                entry.getValue().accept(y, x);
                return;
            }
        }
    }
}
