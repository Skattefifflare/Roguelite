package game.effects;
import game.GameObject;
import game.enemies.*;
import java.util.List;
import game.Player;


// these interfaces declare capabilities that effects would like to have.
// these capabilities are written in the form of interface queries.
//
public interface EffectQueries{
    public interface EnemyQuery{
        List<Enemy> getEnemies();
    }
    public interface PlayerQuery{
        Player getPlayer();
    }
    public interface SpawnQuery{
        void spawn(GameObject object);
    }
}
