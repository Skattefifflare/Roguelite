package game;

import graphics.Texture;
import utils.Vector2D;

import java.util.List;

public class Coins extends GameObject implements PickUpable {
    private final int value;
    private int amount;
    private boolean collected = false;
    private Texture texture;

    public Coins(Vector2D position, Vector2D scale, int amount, int value, Texture texture) {
        super(position, scale);
        this.amount = amount;
        this.value = value;
        this.texture = texture;

    }

    public Coins(Vector2D position, Vector2D scale, Texture texture) {
        this(position, scale, 1, 1, texture);
    }

    @Override
    protected void queueTextures(List<Texture> out) {
        if (!collected){
        out.add(texture);}
    }

    public int getCoins(){
        return amount;
    }
    public int getTotalValue(){
        return value*amount;
    }


    @Override
    public boolean isCollected() {
        return collected;
    }

    @Override
    public boolean canPickup(PickupCollector collector) {
        return collector != null && !collector.isDead() && !collected;
    }

    @Override
    public void onPickup(PickupCollector collector) {
        if (!canPickup(collector)) {
            return;
        }
        collected = true;
        collector.collectCoins(this);
    }

    public void setAmount(int setAmount) {
        if (setAmount < 0) {
            return;
        }
        this.amount = setAmount;


    }
}
