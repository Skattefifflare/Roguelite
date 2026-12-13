package UiInterface;

import utils.ScreenSize;
import utils.Vector2D;

public class PauseMenu extends Menu {

    public PauseMenu(Runnable onResume) {
        super();

        double s = Math.max(ScreenSize.getWidth() / 480.0, ScreenSize.getHeight() / 270.0);

        TextButton resume = new TextButton(new Vector2D(0, 90 * s),  new Vector2D(3*s, 0.75*s), "resume", "buttonsketch", onResume);
        TextButton quit   = new TextButton(new Vector2D(0, 180 * s), new Vector2D(3*s, 0.75*s), "quit game", "buttonsketch", () -> System.exit(0));

        centerButton(resume);
        centerButton(quit);
  

        addChild(resume);
        addChild(quit);    
    }
}