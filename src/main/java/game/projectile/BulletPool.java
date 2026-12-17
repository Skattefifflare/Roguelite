package game.projectile;

import java.util.ArrayList;
import java.util.List;

public class BulletPool {
    private static final List<Bullet> available = new ArrayList<>();
    private static final List<Bullet> active = new ArrayList<>();

    

    public BulletPool(int initalCap){
        for(int i = 0; i < initalCap; i++){
            available.add(new Bullet());
        }
    }


    public static Bullet getBullet(){
        if(available.isEmpty()){
            available.add(new Bullet());
        }

        Bullet bullet = available.remove(available.size() - 1);
        active.add(bullet);
        //Rendering för kulor on runtime?
        return bullet;
    }


    public static void Release (Bullet bullet){ 
        if(active.remove(bullet)){
            bullet.reset();
            available.add(bullet);
        }
    }

    public List<Bullet> getAvailalbe(){
        return available;
    }

    public List<Bullet> getActive() { return active; }

    public static int getActiveCount(){
        return active.size();
    }

    public static int getAvailableCount(){
        return available.size();
    }
}
