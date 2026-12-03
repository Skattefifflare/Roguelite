package game.projectile;

import java.util.ArrayList;
import java.util.List;

public class BulletPool {
    private final List<Bullet> bullets = new ArrayList<>();
    
    //init a set amount of objects at init
    public BulletPool(int initalCap){
        for(int i = 0; i < initalCap; i++){
            bullets.add(new Bullet());
        }
    }


    public Bullet getBullet(){
        for(Bullet bullet : bullets){
            if(!bullet.isActive()){
                return bullet;
            }
        }

        //failsafe if we run out of bullets
        Bullet bullet = new Bullet();
        bullets.add(bullet);

        return bullet;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }
}