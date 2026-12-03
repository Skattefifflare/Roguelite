package game;

import geometry.AABB;

public abstract class Entity extends GameObject{
    protected AABB hitbox;
    protected double speed;
    public Entity(Vector2D position,Vector2D scale,double speed,AABB hitbox){
        super(position, scale);
        this.hitbox = hitbox;
        this.speed = speed;
    }

    protected void move(Vector2D dir,double delta){
        double dx = dir.x * speed * delta;
        double dy = dir.y * speed * delta;

        translate(dx,dy);
    }

    public void translate(double dx, double dy){
        position.x += dx;
        position.y += dy;
        hitbox.setPosition(position);
    }

    public AABB getHitBox(){
        return this.hitbox;
    }
}
