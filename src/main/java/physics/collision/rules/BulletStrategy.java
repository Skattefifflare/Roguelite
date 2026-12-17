package physics.collision.rules;

import java.util.List;

import game.Living;
import game.projectile.Bullet;
import game.projectile.BulletPool;
import game.room.Obstacle;
import geometry.AABB;

/**
 *  Strategy for Bullet Collisions
 * checks and handles collisions between:
 * Bullet and Solid objects
 * Bullet and living objects
 *
 * 
 * @author Jonathan Gustafsson
 */

public class BulletStrategy implements CollisionStrategy {
    private final List<Bullet> bullets;
    private final List<Living> living;
    private final List<Obstacle> obstacles;
    private final List<AABB> walls;

    public BulletStrategy(List<Bullet> bullets, List<Living> living, List<Obstacle> obstacles, List<AABB> walls){
        this.bullets = bullets;
        this.living = living;
        this.obstacles = obstacles;
        this.walls = walls;
    }

    @Override
    public void apply(){
        for(int i = bullets.size() - 1; i >= 0; i--){
            Bullet b = bullets.get(i);

            if (b.isActive()){
                if (hitSolid(b)) b.deactivate();
                else hitLiving(b);
            }
            if (!b.isActive()) BulletPool.Release(b);
        }
    }

    private boolean hitSolid(Bullet b){
        for(Obstacle o : obstacles){
            if (b.getHitBox().intersect(o.getHitBox())) {
                return true;
            }
        }
        for (AABB w : walls) {
            if (b.getHitBox().intersect(w)) {
                return true;
            }
        }
        return false;
    }

    private void hitLiving(Bullet b){
        for(Living target : living){

            if (!b.getHitBox().intersect(target.getHitBox())) continue;

            target.damage(b.onHit(target));
            if(!b.isActive()) return;
        }
    } 
}
