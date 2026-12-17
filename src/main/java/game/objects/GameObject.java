package game.objects;
import utils.Vector2D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Comparator;
import java.util.List;
import graphics.Texture;
import java.util.Collections;


public class GameObject {
    private static final Comparator<GameObject> DRAW_ORDER =
    Comparator.comparingInt((GameObject o) -> o.layer).thenComparingDouble(GameObject::getSortY);
              
    public  Vector2D                position;
    public  int                     layer = 1; // 0 background, 1 entities, 2 bullets
    private GameObject              parent;
    
    protected Map<String,Texture>   textures = new LinkedHashMap<>();
    public  List<GameObject>        children = new ArrayList<>();
    private final List<GameObject>  childrenView = Collections.unmodifiableList(children);
     
    public GameObject(Vector2D position){this.position = position;}

    public void addTexture(String name, Texture texture){textures.put(name, texture);}
    public void removeTexture(String name){textures.remove(name);}
    public Collection<Texture> textures(){return textures.values();}

    public void addChild(GameObject c) {
        if (c.parent != null) c.parent.children.remove(c);
        c.parent = this; 
        children.add(c);
    }
    public void removeChild(GameObject c) {if (children.remove(c)) c.parent = null;}
    public List<GameObject> children() { return childrenView; }

    public Vector2D getWorldPosition() {
        return parent == null ? position : position.add(parent.getWorldPosition());
    }

    public double getSortY() { return position.y(); }

    public void sortChildren() { children.sort(DRAW_ORDER); }   // call after moving things
}
