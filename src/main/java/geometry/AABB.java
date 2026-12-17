package geometry;
import utils.Vector2D;


//offset, scale, something more? we will see?
//Clean up this mess

public final class AABB implements IHitbox{
    public double x,y,w,h;


    public AABB(Vector2D scale,double x,double y, double width, double height ){
        this.x = x;
        this.y = y;
        this.w = width * scale.x;
        this.h = height * scale.y;
    }
    public AABB(Vector2D scale, Vector2D position, double width, double height) {
        this.x = position.x;
        this.y = position.y;
        this.w = width * scale.x;
        this.h = height * scale.y;
}    

    public double left() {return x ;}
    public double top() {return y;}
    public double right() { return x + w;}
    public double bottom() { return y + h;}


    public Vector2D getCenter(){ return new Vector2D(right() / 2, bottom() / 2);}

    @Override
    public void setPosition(Vector2D oPos){
        this.x = oPos.x;
        this.y = oPos.y;
    }

    @Override
    public boolean intersect(IHitbox other){
        return other.intersect(this);
    }

    @Override
    public boolean intersect(AABB other){
        return this.left() < other.right() &&
        this.right() > other.left() &&
        this.top() < other.bottom() &&
        this.bottom() > other.top();
    }

    @Override
    public boolean intersect(Circle other){
        double dx = other.getPosition().x - Math.max(this.left(), Math.min(other.getPosition().x, this.right()));
        double dy = other.getPosition().y - Math.max(this.top(), Math.min(other.getPosition().y, this.bottom()));

        return (dx * dx + dy * dy) < (other.getRadius() * other.getRadius());
    }

    @Override
    public boolean contains(Vector2D point){
        return point.x >= x && point.x < right()
        && point.y >= y && point.y < bottom();
    }
}
