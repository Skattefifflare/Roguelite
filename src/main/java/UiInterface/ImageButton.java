package UiInterface;

import java.util.List;
import game.GameObject;
import graphics.ImageLoader;
import graphics.Texture;
import utils.Vector2D;

public class ImageButton extends GameObject {
    private Texture texture;

    ImageButton(Vector2D pos, Vector2D scale, String textureImage){
        super(pos, Vector2D.one());
        texture = ImageLoader.loadTexture(textureImage);
        texture.scale = scale;
        texture.scalePivot = Vector2D.zero();
    }
    @Override
    protected void queueTextures(List<Texture> out) {
        out.add(texture);
        
    }
    

}
