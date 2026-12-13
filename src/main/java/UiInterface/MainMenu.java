package UiInterface;

import java.util.List;
import game.GameObject;
import utils.ScreenSize;
import utils.Updateable;
import utils.Vector2D;
import graphics.Texture;

public class MainMenu extends GameObject implements Updateable {
    public Texture image;
    public final ImageButton background;
    private final TextButton start;
    private final TextButton quit;
    

    public MainMenu(Vector2D pos, Runnable onStart) {
        super(pos, new Vector2D(1, 1));

        double s = Math.max(ScreenSize.getWidth() / 480.0, ScreenSize.getHeight() / 270.0);

        background = new ImageButton(new Vector2D (0,0), new Vector2D(s, s), "backgroundSlop");;
        start = new TextButton(new Vector2D(0, 60*s), new Vector2D(3*s, 0.75*s), "start", "buttonsketch", onStart);
        quit = new TextButton(new Vector2D(0, 180*s), new Vector2D(3*s, 0.75*s), "quit", "buttonsketch",
                () -> System.exit(0));

        centerButton(start);
        centerButton(quit);

        addChild(background);
        addChild(start);
        addChild(quit);

    }
    public void centerButton(MenuButton button){
        button.SetPosition((ScreenSize.getWidth() - button.getWidth()) / 2.0, button.position.y);
    }

    @Override
    public void update(double delta) {
        start.updateInput();
        quit.updateInput();

    }

    @Override
    protected final void queueTextures(List<Texture> out) {
    }
}
