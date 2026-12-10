package geometry;
import utils.Vector2D;


//offset, scale, something more? we will see?

public final class AABB implements IHitbox{
    public double x,y,w,h;


    public AABB(Vector2D scale,double x,double y, double width, double height ){
        this.x = x;
        this.y = y;
        this.w = width * scale.x;
        this.h = height * scale.y;
    }
    public AABB(Vector2D scale, Vector2D position, double width, double height){
        this.x = position.x;
        this.y = position.y;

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

    public void setPosition(Vector2D oPos){
        this.x = oPos.x;
        this.y = oPos.y;
    }

    public boolean contains(Vector2D point){
        return point.x >= x && point.x < right()
        && point.y >= y && point.y < bottom();
    }
}
