package game.effects;

public interface IEffect {
    default public void applyEffect(EffectContext context){}
    default public void update(EffectContext context, double delta){}
    default public boolean isComplete(){return true;}
    default public void onComplete(EffectContext context, double delta){}
}
