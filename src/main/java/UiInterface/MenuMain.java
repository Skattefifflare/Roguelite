package UiInterface;

import java.util.List;
import game.GameObject;
import utils.Updateable;
import utils.Vector2D;
import graphics.Texture;

public class MenuMain extends GameObject implements Updateable{
    public Texture image;
    private final textButton start;



    public MenuMain(Vector2D pos){
        super(pos, new Vector2D(1, 1));

        start = new textButton(new Vector2D(0, 0), pos, new Vector2D(150, 35), "start");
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
