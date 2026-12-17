package UiInterface;

import utils.ScreenSize;
import utils.Vector2D;
import graphics.Texture;

public class MainMenu extends Menu {
    public Texture image;

    public MainMenu(Runnable onStart) {
        this(null, onStart);
    }

    public MainMenu(Runnable onResume, Runnable onStart) {
        super();

        double bgscale = Math.max(ScreenSize.getWidth() / 480, ScreenSize.getHeight() / 270.0);
        ImageButton background = new ImageButton(new Vector2D(0, 0), new Vector2D(bgscale, bgscale), "backgroundSlop");
        addChild(background);

        if (onResume != null) {
            addChild(createButton("Resume", "buttonsketch", onResume));
        }
        addChild(createButton("Start", "buttonsketch", onStart));
        addChild(createButton("Quit", "buttonsketch", () -> System.exit(0)));

        centerButtons();
    }
}