package game.objects.enemies;
import java.awt.Color;
import game.objects.GameObject;
import graphics.Texture;
import utils.Vector2D;


public class Healthbar extends GameObject{
    public Texture healthbar;
    private double maxHp;
    private double scaleX = 20;

    public Healthbar(Vector2D pos, double maxHp){
        super(new Vector2D(0, -10));
        this.maxHp = maxHp;

        healthbar = new Texture("whitepixel.png");
        healthbar.color = Color.red;
        healthbar.scale = new Vector2D(scaleX, 3);
        healthbar.origin = healthbar.scale.multiplied(0.5); // centering

        textures.put("healthbat", healthbar);
    }

    public void update(double currentHp){
        healthbar.scale = new Vector2D(
            Math.max(0, currentHp/maxHp * healthbar.scale.x()),
            healthbar.scale.y()
        );
    }
}
