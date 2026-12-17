package game.projectile;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import game.Entity;
import game.Living;
import geometry.AABB;
import graphics.ImageLoader;
import graphics.Texture;
import utils.Vector2D;


public class Bullet extends Entity{
    private final Texture bulletTexture;
    private final Set<Living> alreadyHit = new HashSet<>(); //TODO: when adding bounce logic we need to make it so we can hit the same enemy again

    private boolean active;
    private Vector2D velocity;
    private Team team;
    private int damage;
    private int pierceLeft;
    //TODO: Add bounce logic
    //TODO: make sizing work
    //TODO: make textures changeable


    //Add list of Effects


    public Bullet(){
        super(Vector2D.zero(), new Vector2D(0.2, 0.2),new AABB(new Vector2D(0.2, 0.2),new Vector2D(0,0), 1, 1));
        this.active = false;
        this.velocity = Vector2D.zero(); 

        bulletTexture = ImageLoader.loadTexture("bullet");
    }

    public void init(Vector2D startPos, Vector2D dir, WeaponStats stats, Team team){
        this.position.x = startPos.x;
        this.position.y = startPos.y;
        this.velocity = Vector2D.multiply(dir, stats.bulletSpeed);
        bulletTexture.setRotation(Math.atan2(dir.y, dir.x));

        this.team = team;
        damage = stats.bulletDamage;
        pierceLeft = stats.pierce;
        this.active = true;
    }

    //TODO: Method to return damage see if it can be integrated with the enemy states.
    //TODO: Needs to be called through a shared Collision resolving class i think.
    //Am currently working on such a class, but need to figure out a good way to abstract it.
    public int onHit(Living target){
        if(!active || target.getTeam() == team || !alreadyHit.add(target)) return 0; //no hit
        if(pierceLeft-- <= 0) deactivate(); //check pierce count the lower it by 1, if 0 deactivate.
        return damage;
    }

    @Override 
    public void update(double dt){
        if(!active) return;
        move(velocity, dt);
    }

    @Override
    protected final void queueTextures(List<Texture> out) {
        if(!active) return;
        out.add(bulletTexture);
    }


    public void reset(){
        position = Vector2D.zero();
        velocity = Vector2D.zero();
        alreadyHit.clear();
        deactivate();
    }


    public void deactivate(){
        active = false;
    }

    public boolean isActive(){
        return active;
    }
}
