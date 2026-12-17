package game.projectile;
import utils.Vector2D;

/**
 * Component which gives entities shooting capabilities
 * 
 * @author Jonathan Gustafsson
 */

public class ShootingComponent {
 
    private  final WeaponStats stats;
    private final Team team; // are we owned by an ENEMY or PLAYER
    private double cooldown = 0;

    public ShootingComponent(WeaponStats stats, Team team){
        this.stats = stats;
        this.team = team;
    }

    
    public void update(double dt){
        if(cooldown > 0){
            cooldown -= dt;
        }
    }

    public void shoot(Vector2D pos1, Vector2D pos2){

        if(!canShoot()) return;
        
        //Starting aim and rotation for our bullet
        Vector2D aim = new Vector2D(pos2.x - pos1.x, pos2.y - pos1.y);
        double base = Math.atan2(aim.y, aim.x);

        //Loop for every bullet that should be shot. 
        for (int i = 0; i < stats.count; i++) {
            //Calculates offset based on spreadAngle and amount of bullets
            double offset = stats.count == 1 ? 0
            : stats.spreadAngle * ((double) i / (stats.count - 1) - 0.5);

            //Calculates direction for each bullet
            Vector2D dir = new Vector2D(Math.cos(base + offset), Math.sin(base + offset));

            //"Creates" bullet
            Bullet bullet = BulletPool.getBullet();
            bullet.init(pos1, dir, stats, team);
        }

        cooldown = stats.fireDelay; // reset shoot cooldown
    }

    public boolean canShoot(){
        return cooldown <= 0;
    }
    
}