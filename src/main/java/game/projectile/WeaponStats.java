package game.projectile;

//Holds stats such as firerate,spread,damage,bounce count etc

import utils.Vector2D;

public enum TEAM{ PLAYER, ENEMY}

public class WeaponStats {
    public double fireDelay;
    public double bulletSpeed;
    public int bulletDamage;
    public Vector2D size = Vector2D.one();
    public int count = 1;
    public double spreadAngle = 0;
    public int pierce = 0;

    //Init values for weapon stats
    public WeaponStats(double fireDelay, double bulletSpeed, int bulletDmg){
        this.fireDelay = fireDelay;
        this.bulletSpeed = bulletSpeed;
        this.bulletDamage = bulletDmg;
    }

    public WeaponStats(double fireDelay, double bulletSpeed, int bulletDmg, Vector2D size, int count, double spread, int pierce){
        this.fireDelay = fireDelay;
        this.bulletSpeed = bulletSpeed;
        this.bulletDamage = bulletDmg;
        this.size = size;
        this.count = count;
        this.spreadAngle = spread;
        this.pierce = pierce;
    }
}