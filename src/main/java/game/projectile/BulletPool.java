package game.projectile;

import java.util.ArrayList;
import java.util.List;

public class BulletPool {
    private static final List<Bullet> available = new ArrayList<>(); // Bullets we have in the pool not in use
    private static final List<Bullet> active = new ArrayList<>(); // Bullets alive in the game world

    
    //init a set amount of bullets at init
    public BulletPool(int initalCap){
        for(int i = 0; i < initalCap; i++){
            available.add(new Bullet());
        }
    }

    //Adds a bullet to the active list
    public static Bullet getBullet(){
        if(available.isEmpty()){
            available.add(new Bullet());
        }

        Bullet bullet = available.remove(available.size() - 1);
        active.add(bullet);
        return bullet;
    }

    //Removes a bullet from the active list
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

    //debugging methods to see if it works correctly
    public static int getActiveCount(){
        return active.size();
    }

    public static int getAvailableCount(){
        return available.size();
    }
}
