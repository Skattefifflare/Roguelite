package UiInterface;

import utils.ScreenSize;
import utils.Vector2D;
import graphics.Texture;

public class MainMenu extends Menu {
    public Texture image;

    

    public MainMenu(Runnable onStart) {
        super();

        double bgscale = Math.max(ScreenSize.getWidth() / 480, ScreenSize.getHeight() / 270.0);

        ImageButton background = new ImageButton(new Vector2D (0,0), new Vector2D(bgscale, bgscale), "backgroundSlop");;
        TextButton start =  makeButton("Start", "buttonsketch", onStart);
        TextButton quit =  makeButton("Quit", "buttonsketch", () -> System.exit(0));


        addChild(background);
        addChild(start);
        addChild(quit);

        centerButtons();
    }
}
