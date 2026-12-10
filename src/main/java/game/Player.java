package game;
import input.InputFacade;
import graphics.Sprite;
import input.KeyActions;
import java.awt.Color;
import java.util.List;
import geometry.AABB;
import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import utils.Vector2D;

public class Player extends Entity implements PickupCollector {
    private Sprite idle_sprite;
    private Sprite run_sprite;
    private Sprite currentSprite;

    private Texture text;
    private double speed;

    private int coins;

    private int maxHp = 3;
    private int hp = 3;
    private double hpCoolDownTimer = 0.0;
    private double hpCoolDownDuration = 1.5;
    private boolean dead = false;

    public Player(){
        super(new Vector2D(100,100), new Vector2D(3, 3),new AABB(1,100,100,16 *3,16*3));
        idle_sprite = new Sprite("BIRDMANIDLE", 16, 16, 5, 0.2 );
        run_sprite = new Sprite("BIRDMANRUNS", 16, 16, 7, 0.05);
        currentSprite = idle_sprite;

        text = TextHandler.createTextTexture("hello world", "MinecraftSeven", FontSizes.medium, Color.WHITE);
        text.scale = new Vector2D(0.5, 0.5);
        text.offset.y = -50;
        speed = 250;

    }

    public int getCoins(){return coins;}

    public void collectCoins(Cash coin) {
        if (isDead() || coin == null || coin.isCollected()) {
            return;
        }

        int value = coin.getTotalValue();
        if (value > 0) {
            this.coins += value;
            coin.collect();
        }
    }

    public int getHp() {
        return this.hp;
    }

    public int getMaxHp() {
        return this.maxHp;
    }

    public boolean isDead() {
        return this.dead;
    }

    public void takeDamage(int amount) {
        if (this.dead  || this.hpCoolDownTimer > 0.0 || amount <= 0) {
            return;
        }

        this.hp = Math.max(0, this.hp - amount);
        this.hpCoolDownTimer = this.hpCoolDownDuration;

        if (this.hp == 0) {
            this.die();
        }
    }

    private void die() {
        this.dead = true;
        this.text = TextHandler.createTextTexture("DEAD", "MinecraftSeven", FontSizes.medium, Color.RED);
        this.text.scale = new Vector2D(0.5, 0.5);
        this.text.offset.y = -50.0;
    }



    @Override
    protected final void queueTextures(List<Texture> out) {
        out.add(currentSprite.getCurrentFrame());
        out.add(text);
    }

    @Override
    public void update(double delta) {
        var direction = getDirection();

        if (this.hpCoolDownTimer > 0.0) {
            this.hpCoolDownTimer = Math.max(0.0, this.hpCoolDownTimer - delta);
        }

        if (this.dead) {
            this.updateSprite(delta, this.idle_sprite);
            return;
        }


        super.move(Vector2D.multiply(direction, speed), delta);

        if (direction.getLength() != 0) {
            updateSprite(delta, run_sprite);
        }
        else{
            updateSprite(delta, idle_sprite);
        }
        if (direction.x < 0){
            scale.x = -Math.abs(scale.x);
        }
        else if (direction.x > 0) {
            scale.x = Math.abs(scale.x);
        }
        /*
        idle_spritef (MouseFacade.justClicked(MouseButtons.left)){
            position.y += 100;
        }
        position.x += MouseFacade.getScroll();

        if (MouseFacade.justClicked(MouseButtons.right)){
            position = MouseFacade.getEventPos(MouseButtons.right);
        }
        if (MouseFacade.clicked(MouseButtons.middle)){
            position = MouseFacade.getMousePos();
        }
        */

    }

    private Vector2D getDirection(){
        Vector2D direction = new Vector2D(
            (InputFacade.pressed(KeyActions.moveRight) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveLeft) ? 1 : 0),
            (InputFacade.pressed(KeyActions.moveDown) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveUp) ? 1 : 0)
        );
        direction.normalize();
        return direction;
    }
     /*
    private void move(Vector2D direction, double delta){
        position.x += direction.x * speed * delta;
        position.y += direction.y * speed * delta;

    }
     */

    private void updateSprite(double delta, Sprite new_sprite){
        if (new_sprite == null || currentSprite == new_sprite) {
            currentSprite.update(delta);
            return;
        }

        currentSprite.reset();
        currentSprite = new_sprite;
        currentSprite.update(delta);
    }

}
