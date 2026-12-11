package physics.collision;

import game.Living;
import game.Player;
import game.projectile.Bullet;
import geometry.AABB;
import utils.Vector2D;

public class GameCollisions {
    static CollisionRules create(){
        var rules = new CollisionRules();

        //rules.on(Player.class, )
        rules.on(Player.class, Bullet.class, GameCollisions::shotDamage);

        return rules;
    }


    private static void pushOut(Living mover, AABB solid){
        Vector2D MTV = CollisionMath.getMTV(mover.getHitBox(), solid);
        mover.translate(MTV.x,MTV.y);
    }

    private static void shotDamage(Living target, Bullet bullet){

    }
}
