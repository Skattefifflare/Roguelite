package game.effects;
import java.util.Map;
import game.*;


// this class has references to the source and target, and
// a set of queries, i.e. what the effect would like to
// know about or do to the world outside it.
public class EffectContext{
    public GameObject source, target; // change to correct type later

    private Map<Class<?>, Object> capabilities;


    public EffectContext(GameObject source,GameObject target,Map<Class<?>, Object> capabilities){
        this.source = source;
        this.target = target;
        this.capabilities = capabilities;
    }

    public <T> T get(Class<T> query) {
        Object c = capabilities.get(query);
        if (c == null) throw new IllegalStateException(query.getSimpleName() + " missing from requires()");
        return query.cast(c);
    }
}
