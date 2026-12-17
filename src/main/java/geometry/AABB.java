package geometry;
import utils.Vector2D;


/**
 * Class for square HitBox
 * used for all areas where we need to detect things on screen
 * 
 * @author Jonathan Gustafsson
 */

public final class AABB implements IHitbox{
    public double x,y,w,h;
    private double offsetX,offsetY;

    public AABB(Vector2D scale,Vector2D position, double width, double height) {
        this.x = position.x;
        this.y = position.y;
        this.w = width * scale.x;
        this.h = height * scale.y;
    }    

    public AABB(Vector2D size,Vector2D position, double width, double height, Vector2D offset) {
        this.w = width * size.x;
        this.h = height * size.y;
        this.offsetX = offset.x * size.x;
        this.offsetY = offset.y * size.y;
        setPosition(position);
    } 

    public double left() {return x ;}
    public double top() {return y ;}
    public double right() { return x + w;}
    public double bottom() { return y + h;}


    //public Vector2D getCenter(){ return new Vector2D(right() / 2, bottom() / 2);}

    @Override
    public void setPosition(Vector2D oPos){
        this.x = oPos.x + offsetX;
        this.y = oPos.y + offsetY;
    }

    @Override
    public boolean intersect(AABB other){
        return this.left() < other.right() &&
        this.right() > other.left() &&
        this.top() < other.bottom() &&
        this.bottom() > other.top();
    }

    @Override
    public boolean contains(Vector2D point){
        return point.x >= x && point.x < right()
        && point.y >= y && point.y < bottom();
    }
}
