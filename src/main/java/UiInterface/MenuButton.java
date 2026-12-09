
package UiInterface;

import game.GameObject;
import geometry.AABB;
import graphics.ImageLoader;
import graphics.Texture;
import input.mouse.MouseFacade;
import input.mouse.MouseButtons;
import utils.Vector2D;
import java.util.List;

public abstract class MenuButton extends GameObject{
    private AABB bounds;
    private Texture texture;
    

    private boolean hovered = false;
    private boolean pressed = false;



    public MenuButton(Vector2D localPos, Vector2D worldPos, Vector2D size, String textureName) {
        super(localPos, new Vector2D(1, 1));
        this.bounds = new AABB(1, worldPos.x, worldPos.y, size.x, size.y);
        texture = ImageLoader.loadTexture(textureName);
        texture.scale = new Vector2D(size.x, size.y);
    }

    protected abstract void onClick();

    protected abstract void whileHovered();

        public boolean updateInput() {
        hovered = bounds.contains(MouseFacade.getMousePos());
        boolean clicked = false;

        if (hovered){
            whileHovered();
        }



        if (hovered && MouseFacade.justClicked(MouseButtons.left)) {
            pressed = true;
        }
      
        if (MouseFacade.justReleased(MouseButtons.left)) {
        clicked = pressed && hovered;
        pressed = false;
        }
        if (clicked){
            onClick();
        }
        return clicked;
    }
    public Texture getTexture() {
        return texture;
    }
    @Override
    public void queueTextures(List<Texture> out) { 
        out.add(texture); 
    }
}   