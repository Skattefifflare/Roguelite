package UiInterface;

import java.util.List;
import game.GameObject;
import utils.Updateable;
import utils.Vector2D;
import graphics.Texture;

public class MainMenu extends GameObject implements Updateable{
    public Texture image;
    public final MenuButton background;
    private final TextButton start;



    public MainMenu(Vector2D pos){
        super(pos, new Vector2D(1, 1));

        start = new TextButton(new Vector2D(300, 60), new Vector2D(3, 1), "start", "buttonsketch");
        background = new TextButton(new Vector2D(130, 0), new Vector2D(1, 1), "", "backgroundSlop"); 
        addChild(background);
        addChild(start);
        
    }    
    @Override
    public void update(double delta) {
        start.updateInput(); {
        
        
       }
    }
    @Override
    protected final void queueTextures(List<Texture> out) {
    }
}
