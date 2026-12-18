package game.objects.enemies;
import utils.Vector2D;

interface EnemyState {
    default void    startState(Enemy e) {}
    void            update(Enemy e, double delta);
    default void    endState(Enemy e) {}
}

enum EnemyAnimation {idle, run, attack}

class ChaseState implements EnemyState {
    @Override
    public void startState(Enemy e) {e.setAnimation(EnemyAnimation.run);}

    @Override
    public void update(Enemy e, double delta) {
        e.animate(delta);

        double speed = e.getspeed();
        Vector2D diff = e.DistToPlayer();
        diff = diff.normalized();

        //e.move(Vector2D.multiply(diff, speed), delta);
        
        if (diff.x() > 0) {
            e.flip(false);
        } else if (diff.x() < 0) {
            e.flip(true);
        }
    }
}

class IdleState implements EnemyState {
    public void startState(Enemy e) {
        e.setAnimation(EnemyAnimation.idle);
    }

    @Override
    public void update(Enemy e, double delta) {
        e.animate(delta);
   
    }
}

class AttackState implements EnemyState {
    double timer;
    boolean damageDealt;
    double damage = 1;
    double maxRangeDiff = 30;
    private boolean attackFinished = false;
    @Override
    public void startState(Enemy e) {
        timer = 0;
        damageDealt = false;
        e.setAnimation(EnemyAnimation.attack);
        
    }
    public boolean attackFinished(){
        return attackFinished;
    }

    @Override
    public void update(Enemy e, double delta) {
        e.animate(delta);

        Vector2D diff = e.DistToPlayer();
        if (diff.x() > 0) {
            e.flip(false);
        } else if (diff.x() < 0) {
            e.flip(true);
        }

        /*
        Player player = e.getPlayer();
        timer += delta;
        if (timer > 0.3 && !damageDealt && e.getPlayerDiff().getLength() < maxRangeDiff) {
            player.damage(damage);
            damageDealt = true;
        }
        if (timer >= 0.4){
            attackFinished = true;
        }
        */
        
    }
}

class FleeState implements EnemyState {
    @Override
    public void startState(Enemy e) {
        e.setAnimation(EnemyAnimation.run);
    }

    @Override
    public void update(Enemy e, double delta) {
        e.animate(delta);

        /*\
        double speed = e.getspeed();
        Vector2D diff = e.getPlayerDiff();
        diff.normalize();

        e.move(Vector2D.multiply(diff, -speed), delta);
        */
       

        
        Vector2D diff = e.DistToPlayer();
        if (diff.x() > 0) {
            e.flip(false);
        } else if (diff.x() < 0) {
            e.flip(true);
        }
    }
}
