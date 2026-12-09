package game;

public interface PickupCollector {
    boolean isDead();
    int getHp();
    int getMaxHp();

    void collectCoins(Coins coin);

}
