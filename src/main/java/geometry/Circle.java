package geometry;

import utils.Vector2D;

public class Circle implements IHitbox {

    private Vector2D position;
    private double radius;
    private Vector2D scale;

    public Circle(Vector2D position, double radius){
        this.position = position;
        this.radius = radius;
    }

    public Circle(Vector2D position, Vector2D scale ,double radius){
        this.position = position;
        this.scale = scale;
        this.radius = radius;
    }
    




    @Override
    public boolean contains(Vector2D point){
        double dx = position.x - point.x;
        double dy = position.y - point.y;
        return (dx * dx + dy * dy) < (radius * radius);
    }

    public boolean intersects(Circle other){

        return true;
    }

    public boolean intersects(AABB other){
        double dx = position.x - Math.max(other.left(), Math.min(position.x, other.right()));
        double dy = position.y - Math.max(other.top(), Math.min(position.y, other.bottom()));

        return (dx * dx + dy * dy) < (radius * radius);
    }

    @Override
    public void setPosition(Vector2D oPos){
        this.position.x = oPos.x - (this.radius / 2);
        this.position.y = oPos.y - (this.radius / 2);
    }
}
