package game.enemies;

import javax.swing.plaf.TreeUI;

import game.GameObject;
import game.Player;
import graphics.Sprite;
import utils.Vector2D;

//Interface för alla states en Enemy kan ha.
// en konkret subklass av Enemy definierar själv vilka States den har,
// och även vilka states som kan övergå till vilka.
interface EnemyState {
    default void startState(Enemy e) {
    }

    boolean update(Enemy e, double delta);

    default void endState(Enemy e) {
    }
}

// en enum för alla animationer en fiende ska kunna göra.
// vissa fiender kanske kommer ha andra animationer eller inte kunna göra
// dessa. Hantera då saknade animationer i Enemy med en error, eller dela upp
// till flera enums för olika sorters fiender.
enum EnemyAnimation {
    idle, run, attack
}

// Du kommer kanske upptäcka att vissa states behöver fler metoder än
// start, update och end.
// lägg isåfall till de metoderna till den konkreta state-klassen och
// skapa kanske ett minimalt interface för alla fiender som kan använda det
// statet.
class ChaseState implements EnemyState {
    @Override
    public void startState(Enemy e) {
        e.play(currentAnimation, runAnimation);
        // Enemy behöver public metoder som tillåter state att påverka den,
        // exempelvis en metod play för att ändra Sprite.
        // Spriteklassen behöver också ändras så att den skickar ut en signal när
        // en hel loop av en animation har kört. (kommer vara användbart för
        // att veta när attacker ska vara klara)
    }

    @Override
    public boolean update(Enemy e, double delta) {
        Player player = e.getPlayer();
        double speed = e.getspeed();
        Vector2D diff = new Vector2D(player.position.x - e.position.x, player.position.y - e.position.y);
        diff.normalize();

        e.move(Vector2D.multiply(diff, speed), delta);

        if (diff.x < 0) {
            e.scale.x = -Math.abs(e.scale.x);
        } else if (diff.x > 0) {
            e.scale.x = Math.abs(e.scale.x);
        }

        if (diff.getLength() > 20) {
            return true;
        }
    }
}

class IdleState implements EnemyState {
    public void startState(Enemy e) {
        e.play(currentAnimation, idleAnimation);
    }

    @Override
    public boolean update(Enemy e, double delta) {
        Player player = e.getPlayer();
        Vector2D diff = new Vector2D(player.position.x - e.position.x, player.position.y - e.position.y);
        diff.normalize();
        return (diff.getLength() < 20) ? true : false;

    }
}

class attackState implements EnemyState {
    double timer;
    boolean damageDealt;
    double damage = 1;

    @Override
    public void startState(Enemy e) {
        timer = 0;
        damageDealt = false;
        e.play(currentAnimation, attackAnimation)
        
    }

    @Override
    public boolean update(Enemy e, double delta) {
        Player player = e.getPlayer();
        timer += delta;
        if (timer < 0.3 && !damageDealt) {
            player.damage(damage);
        }
        return timer >= 0.4;

    }
}

class fleeState implements EnemyState {
    @Override
    public void startState(Enemy e) {
        e.play(currentAnimation, runAnimation);
    }

    @Override
    public boolean update(Enemy e, double delta) {
        Player player = e.getPlayer();
        double speed = e.getspeed();
        Vector2D diff = new Vector2D(player.position.x - e.position.x, player.position.y - e.position.y);
        diff.normalize();

        e.move(Vector2D.multiply(diff, -speed), delta);

        if (diff.x > 0) {
            e.scale.x = -Math.abs(e.scale.x);
        } else if (diff.x < 0) {
            e.scale.x = Math.abs(e.scale.x);
        }
        return (diff.getLength() > 100) ? true : false;
    }
}
