package game.projectile;

//Holds stats such as firerate,spread,damage,bounce count etc

import utils.Vector2D;



public class WeaponStats {
    public double firerate;
    public double bulletSpeed;
    public int bulletDamage;
    public double lifeSpan;
    public Vector2D size;
    public int count = 1;

    //Init values for weapon stats
    public WeaponStats(double firerate, double bulletSpeed, int bulletDmg, double lifeSpan){
        this.firerate = firerate;
        this.bulletSpeed = bulletSpeed;
        this.bulletDamage = bulletDmg;
        this.lifeSpan = lifeSpan;

    }

    public WeaponStats(double firerate, double bulletSpeed, int bulletDmg, double lifeSpan, Vector2D size, int count){
        this.firerate = firerate;
        this.bulletSpeed = bulletSpeed;
        this.bulletDamage = bulletDmg;
        this.lifeSpan = lifeSpan;
        this.size = size;
        this.count = count;

    }
}