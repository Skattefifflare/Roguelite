package game;

import geometry.AABB;
import graphics.CashTexture;
import graphics.Texture;
import java.util.List;
import utils.Vector2D;

public class Cash extends Entity {
    private final CashTexture cashTexture;
    private final int value;
    private boolean collected = false;

    public Cash(Vector2D position, int value) {
        super(
                position,
                new Vector2D(2, 2),
                new AABB(1, position.x, position.y, 32, 32)
        );
        this.value = value;
        this.cashTexture = new CashTexture("coin");
    }

    public int getTotalValue() {
        return collected ? 0 : value;
    }

    public boolean isCollected() {
        return collected;
    }

    public void collect() {
        this.collected = true;
    }

    @Override
    protected void queueTextures(List<Texture> out) {
        if (!collected && cashTexture != null && cashTexture.getTexture() != null) {
            out.add(cashTexture.getTexture());
        }
    }

    @Override
    public void update(double delta) {}
}