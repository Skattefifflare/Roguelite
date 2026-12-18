package game;
import game.room.*;
import game.objects.Player;
import game.objects.Hearts;

public class LevelHandler {

    private Room room;

    private Player player;
    private Hearts hearts;


    public LevelHandler(Player player){
        this.player = player;
        hearts = new Hearts();
    }
    
    public void update(double delta){
        hearts.setHp(player.getHp());
    }
}
