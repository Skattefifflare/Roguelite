package game.effects;
import java.util.Set;

public interface IEffect {
    default Set<Class<?>> requires() { return Set.of(); }


    default public void applyEffect(EffectContext context){}
    default public void update(EffectContext context, double delta){}
    default public boolean isComplete(){return true;}
    default public void onComplete(EffectContext context, double delta){}
}
