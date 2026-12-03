package game.projectile;

public class ShootingComponent {

    private final BulletPool bulletPool; // get sent this from somewhere
    private  final BulletStats stats;

    private double cooldown; //for storing temp time between shots?

    public ShootingComponent(BulletPool bulletpool, BulletStats stats){
        this.bulletPool = bulletpool;
        this.stats = stats;
    }

    //
    public void update(double dt){
        cooldown -= dt;

        
    }

    public void shoot(double dt){

        if(cooldown > 0) return;

        
        Bullet bullet = bulletPool.getBullet();

        bullet.activate(); //appropriate fields maybe some kind of dir * dt * speed ?
        // run positional update

        cooldown = stats.firerate; // reset shoot cooldown
    }

    //TODO: implement some kind of UI component to visualise bullets left and reload time
    
}