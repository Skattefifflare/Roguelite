package game.effects;
import java.util.Set;
import game.*;


// this class has references to the source and target, and
// a set of queries, i.e. what the effect would like to
// know about or do to the world outside it.
public class EffectContext{
    public GameObject source, target; // change to correct type later
    public Set<Class<?>> queries;
    public Set<Class<?>> granted;
}
