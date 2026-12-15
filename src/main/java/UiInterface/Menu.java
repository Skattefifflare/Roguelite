package UiInterface;

import java.util.ArrayList;
import java.util.List;

import game.GameObject;
import graphics.Texture;
import utils.ScreenSize;
import utils.Updateable;
import utils.Vector2D;

public abstract class Menu extends GameObject implements Updateable {
    protected final double btscale =
        Math.max(ScreenSize.getWidth() / 600.0, ScreenSize.getHeight() / 600.0);
    public Menu(){
        super(Vector2D.zero(), Vector2D.one());

}
   protected TextButton makeButton(String label, String textureName, Runnable action) {
    return new TextButton(Vector2D.zero(),
            new Vector2D(3 * btscale, 0.75 * btscale),
            label, textureName, action);
    }
    private final double renderScale = 1.25;

    protected void centerButtons() {
        double screenW = ScreenSize.getWidth() / renderScale;
        double screenH = ScreenSize.getHeight() / renderScale;
        double padding = screenH * 0.05;

        int count = 0;
        double totalHeight = 0;

        // First pass: count the buttons and add up their heights
        for (int i = 0; i < getChildren().size(); i++) {
            if (getChildren().get(i) instanceof MenuButton b) {
                totalHeight += b.getHeight();
                count++;
            }
        }
        if (count == 0) return;

        totalHeight += padding * (count - 1);

        // Second pass: place them from the top of the group downwards
        double y = (screenH - totalHeight) / 2.0;
        for (int i = 0; i < getChildren().size(); i++) {
            if (getChildren().get(i) instanceof MenuButton b) {
                b.setPosition((screenW - b.getWidth()) / 2.0, y);
                y += b.getHeight() + padding;
            }
        }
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
