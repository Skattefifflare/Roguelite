package game.enemies;
import game.Player;
import utils.Vector2D;

interface EnemyState {
    default void startState(Enemy e) {
    }

    boolean update(Enemy e, double delta);

    default void endState(Enemy e) {
    }
}

enum EnemyAnimation {
    idle, run, attack
}

class ChaseState implements EnemyState {
    @Override
    public void startState(Enemy e) {
        e.setAnimation(EnemyAnimation.run);
    }

    @Override
    public boolean update(Enemy e, double delta) {
        e.animate(delta);

        double speed = e.getspeed();
        Vector2D diff = e.getPlayerDiff();
        diff.normalize();

        e.move(Vector2D.multiply(diff, speed), delta);

        if (diff.x > 0) {
            e.flipSprite(false);
        } else if (diff.x < 0) {
            e.flipSprite(true);
        }

        if (e.getPlayerDiff().getLength() > 20) {
            return true;
        }
        return false;
    }
}

class IdleState implements EnemyState {
    public void startState(Enemy e) {
        e.setAnimation(EnemyAnimation.idle);
    }

    @Override
    public boolean update(Enemy e, double delta) {
        e.animate(delta);

        Player player = e.getPlayer();
        if (player == null)return false;

        Vector2D diff = new Vector2D(player.position.x - e.position.x, player.position.y - e.position.y);
        //diff.normalize();
        return (diff.getLength() < 10) ? true : false;
    }
}

class AttackState implements EnemyState {
    double timer;
    boolean damageDealt;
    double damage = 1;
    double maxRangeDiff = 30;

    @Override
    public void startState(Enemy e) {
        timer = 0;
        damageDealt = false;
        e.setAnimation(EnemyAnimation.attack);
        
    }

    @Override
    public boolean update(Enemy e, double delta) {
        e.animate(delta);

         Vector2D diff = e.getPlayerDiff();
        if (diff.x > 0) {
            e.flipSprite(false);
        } else if (diff.x < 0) {
            e.flipSprite(true);
        }

        Player player = e.getPlayer();
        timer += delta;
        if (timer > 0.3 && !damageDealt && e.getPlayerDiff().getLength() < maxRangeDiff) {
            player.damage(damage);
            damageDealt = true;
        }
        return timer >= 0.4;

    }
}

class FleeState implements EnemyState {
    @Override
    public void startState(Enemy e) {
        e.setAnimation(EnemyAnimation.run);
    }

    @Override
    public boolean update(Enemy e, double delta) {
        e.animate(delta);

        double speed = e.getspeed();
        Vector2D diff = e.getPlayerDiff();
        diff.normalize();

        e.move(Vector2D.multiply(diff, -speed), delta);

        if (diff.x > 0) {
            e.flipSprite(false);
        } else if (diff.x < 0) {
            e.flipSprite(true);
        }
        return false;
    }
}
