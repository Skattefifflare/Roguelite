package game;

import java.awt.Color;
import java.util.List;
import graphics.ImageLoader;
import graphics.Texture;
import input.mouse.MouseButtons;
import input.mouse.MouseFacade;
import utils.ScreenSize;
import utils.Vector2D;

public class GameOverMenu extends GameObject {
    private final Texture buttonTexture;
    private final double buttonWidth;
    private final double buttonHeight;
    private boolean visible = false;

    public GameOverMenu() {
        super(Vector2D.zero(), Vector2D.one());

        Texture base = ImageLoader.loadTexture("restart_button");
        double btnScale = 4.0;

        this.buttonWidth = base.image.getWidth() * btnScale;
        this.buttonHeight = base.image.getHeight() * btnScale;

        double x = (ScreenSize.getWidth() - buttonWidth) / 2.0;
        double y = (ScreenSize.getHeight() - buttonHeight) / 2.0;

        this.buttonTexture = new Texture(
                base.image,
                Color.white,
                new Vector2D(x, y),
                new Vector2D(btnScale, btnScale)
        );
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean restartClicked() {
        if (!visible) return false;
        if (!MouseFacade.justClicked(MouseButtons.left)) return false;

        Vector2D clickPos = MouseFacade.getEventPos(MouseButtons.left);
        double x = buttonTexture.offset.x;
        double y = buttonTexture.offset.y;

        return clickPos.x >= x && clickPos.x <= x + buttonWidth
                && clickPos.y >= y && clickPos.y <= y + buttonHeight;
    }

    @Override
    protected void queueTextures(List<Texture> out) {
        if (!visible) return;
        out.add(buttonTexture);
    }
}