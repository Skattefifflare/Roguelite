package game.projectile;
import utils.Vector2D;

public class ShootingComponent {
 
    private  final WeaponStats stats;

    private double cooldown = 0;

    public ShootingComponent(WeaponStats stats){
        this.stats = stats;
    }

    public void update(double dt){
        if(cooldown > 0){
            cooldown -= dt;
        }
    }

    //todo: ADD distance calculation between two points

    public void shoot(Vector2D pos1, Vector2D pos2){

        if(cooldown > 0) return;
        
        Bullet bullet = BulletPool.getBullet();

        //Creates direction vector
        Vector2D dir = new Vector2D(pos2.x - pos1.x, pos2.y - pos1.y);
        dir.normalize();

        //sets init pos and target vector
        bullet.init(pos1, dir, stats);


        cooldown = stats.firerate; // reset shoot cooldown
    }

    //useful for entitiy systems
    public boolean canShoot(){
        return cooldown <= 0;
    }
    
}