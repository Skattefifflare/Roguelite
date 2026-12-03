package game.effects;


public class HealSourceEffect implements IEffect {
    // heals once each second
    private int healAmount;
    private int seconds;
    private double timer;
    public HealSourceEffect(int healAmount, int seconds){
        this.healAmount = healAmount;
        this.seconds = seconds;
    }

    @Override public void update(EffectContext world, double delta){
        timer += delta;
        if (timer >= 1){
            timer = 0;
            seconds--;
            //world.source().hp += healAmount;
        }
    }
    @Override
    public boolean isComplete(){
        return seconds <= 0 ? true : false;
    }
}
