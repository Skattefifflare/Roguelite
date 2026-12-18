package graphics;

import utils.Vector2D;

public class CashTexture {
    private final Texture texture;

    public CashTexture(String name) {
        this.texture = ImageLoader.loadTexture(name);
        if (this.texture != null) {
            this.texture.scale = new Vector2D(1.0, 1.0);
        }
    }

    public Texture getTexture() {
        return texture;
    }
}