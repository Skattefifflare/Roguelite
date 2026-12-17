
package UiInterface;

import game.GameObject;
import geometry.AABB;
import graphics.ImageLoader;
import graphics.Texture;
import input.mouse.MouseFacade;
import input.mouse.MouseButtons;
import utils.Vector2D;
import java.util.List;

public abstract class MenuButton extends GameObject {
    protected AABB bounds;
    protected Texture texture;

    private boolean hovered = false;
    private boolean pressed = false;

    public MenuButton(Vector2D pos, Vector2D scale, String textureName) {
    super(pos, Vector2D.one());
    texture = ImageLoader.loadTexture(textureName);
    texture.scale = scale;
    texture.scalePivot = Vector2D.zero();
    this.bounds = new AABB(scale, pos, texture.image.getWidth(), texture.image.getHeight());
}

    public void setPosition(double x, double y){
        position.x = x;
        position.y = y;
        bounds.setPosition(position);
    }
    protected abstract void onClick();

    protected abstract void whileHovered();

    public void updateInput() {
        hovered = bounds.contains(MouseFacade.getMousePos());
        boolean clicked = false;

        if (hovered) {
            whileHovered();
        }

        if (hovered && MouseFacade.justClicked(MouseButtons.left)) {
            pressed = true;
        }

        if (MouseFacade.justReleased(MouseButtons.left)) {
            clicked = pressed && hovered;
            pressed = false;
        }
        if (clicked) {
            onClick();
        }
    }

    public double getWidth() {
        return texture.image.getWidth() * texture.scale.x * getScale().x;
    }

    public double getHeight() {
        return texture.image.getHeight() * texture.scale.y * getScale().y;
    }

    @Override
    public void queueTextures(List<Texture> out) {
        out.add(texture);
    }
}