package UiInterface;

import java.util.List;
import game.GameObject;
import utils.Updateable;
import utils.Vector2D;
import graphics.Texture;

public class MainMenu extends GameObject implements Updateable {
    public Texture image;
    public final MenuButton background;
    private final TextButton start;
    private final TextButton quit;
    private double middlescreen;

    public MainMenu(Vector2D pos, Runnable onStart) {
        super(pos, new Vector2D(1, 1));
        middlescreen = 350;
        start = new TextButton(new Vector2D(middlescreen, 60), new Vector2D(3, 1), "start", "buttonsketch", onStart);
        background = new TextButton(new Vector2D(0, 0), new Vector2D(2.1, 2.1), "", "backgroundSlop", () -> {
        });
        quit = new TextButton(new Vector2D(middlescreen, 210), new Vector2D(3, 1), "quit", "buttonsketch",
                () -> System.exit(0));
        addChild(background);
        addChild(start);
        addChild(quit);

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
