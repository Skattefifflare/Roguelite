package graphics;
import java.util.List;
import utils.Vector2D;

public interface Renderable {
    public List<Texture> getTextures();
    public Vector2D getPosition();
    public Vector2D getScale();

    default List<? extends Renderable> getChildren() { return List.of(); }
}
