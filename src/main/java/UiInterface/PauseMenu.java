package UiInterface;

import utils.ScreenSize;
import utils.Vector2D;

public class PauseMenu extends Menu {

    public PauseMenu(Runnable onResume) {
        super();
        
        TextButton resume = new TextButton(new Vector2D(0, 0), new Vector2D(3*btscale, 0.75*btscale), "start", "buttonsketch", onResume);
        TextButton quit = new TextButton(new Vector2D(0, 0), new Vector2D(3*btscale, 0.75*btscale), "quit", "buttonsketch",
                () -> System.exit(0));

        addChild(resume);
        addChild(quit);    

        centerButtons();
    }
}