package game.collision.geometry;

import utils.Vector2D;

/**
 * Class for square HitBox
 * used for all areas where we need to detect things on screen.
 * 
 * @author Jonathan Gustafsson
 */


public class AABB implements IHitbox{
    private double x,y,w,h; 
    private final double pivotX,pivotY;
    private double offsetX,offsetY;

    public AABB(Vector2D position,double width, double height){
        this(position, width, height, Vector2D.zero(), Vector2D.zero());
    }

    public AABB(Vector2D position,double width, double height,Vector2D pivot){
        this(position, width, height, pivot, Vector2D.zero());
    }

    public AABB(Vector2D position,double width, double height,Vector2D pivot, Vector2D offset){
        this.w = width;
        this.h = height; 
        this.pivotX = pivot.x();
        this.pivotY = pivot.y();
        this.offsetX = offset.x();
        this.offsetY = offset.y();
        setPosition(position); //sets the position
    }

    public double top() {return y;}
    public double bottom() {return y + h;}

    public double left() {return x;}
    public double right() {return x + w;}


    @Override
    public void setPosition(Vector2D Opos){
        this.x = Opos.x() - pivotX + offsetX;
        this.y = Opos.y() - pivotY + offsetY;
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
        return point.x() >= x && point.x() < right()
        && point.y() >= y && point.y() < bottom();
    }

}
