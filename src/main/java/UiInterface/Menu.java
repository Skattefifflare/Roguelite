package UiInterface;

import java.util.List;

import game.GameObject;
import graphics.Texture;
import utils.ScreenSize;
import utils.Updateable;
import utils.Vector2D;

public abstract class Menu extends GameObject implements Updateable {
    public Menu(){
        super(Vector2D.zero(), Vector2D.one());

}

    protected void centerButton(MenuButton b) {
        b.setPosition((ScreenSize.getWidth() - b.getWidth()) / 2.0, b.position.y);
    }
    @Override
    public void update(double delta) {
        for (int i = 0; i < getChildren().size(); i++) {
            if (getChildren().get(i) instanceof MenuButton b) b.updateInput();
        }
    }


    @Override
    protected final void queueTextures(List<Texture> out) {}
}
