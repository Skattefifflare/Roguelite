package game.objects;
import graphics.Texture;
import utils.Vector2D;

public final class Hearts extends GameObject {
    private static final int SCALE      = 2;
    private static final int PADDING    = 2;

    private final Texture base = new Texture("heart");
    private int shown = 0;

    public Hearts() {
        super(new Vector2D(6, 6));
    }

    public void setHp(int hp) {
        hp = Math.max(0, hp);
        for (int i = shown; i < hp; i++) addTexture("heart" + i, newHeart(i));
        for (int i = shown - 1; i >= hp; i--) removeTexture("heart" + i);
        shown = hp;
    }

    private Texture newHeart(int i) {
        var t = new Texture(base.image);
        t.scale  = new Vector2D(SCALE, SCALE);
        t.offset = new Vector2D(i * (base.image.getWidth() * SCALE + PADDING), 0);
        return t;
    }
}
