package game;
import input.InputFacade;
import graphics.Sprite;
import input.KeyActions;
import java.awt.Color;
import java.util.List;

import game.projectile.ShootingComponent;
import game.projectile.Team;
import game.projectile.WeaponStats;
import geometry.AABB;
import graphics.Sprite;
import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import input.InputFacade;
import input.KeyActions;
import input.mouse.MouseButtons;
import input.mouse.MouseFacade;
import utils.Vector2D;

public class Player extends Living implements PickupCollector{
    private Sprite spriteIdle;
    private Sprite spriteRun;
    private Sprite currentSprite;
    private int cash;
    private int maxHp = 3;
    private Texture text;
    private double speed;


    private ShootingComponent shooting;

    public Player(){
        super(new Vector2D(100,100), Vector2D.one(),new AABB(Vector2D.one(), new Vector2D(100,100),20 ,32, new Vector2D(6,0)), 3, Team.PLAYER);
        spriteIdle = new Sprite("PlayerIdle", 32, 32, 4, 0.2 );

        spriteRun = new Sprite("PlayerRunnnig", 32, 32, 6, 0.2);
        currentSprite = spriteIdle;

        text = TextHandler.createTextTexture("      STEVE", "MinecraftSeven", FontSizes.medium, Color.WHITE);
        text.scale = new Vector2D(0.5, 0.5);
        speed = 50;

        shooting = new ShootingComponent(new WeaponStats(0.4, 100, 10), Team.PLAYER);
    }

    @Override
    public void die() {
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

        if (isDead()) {
            currentSprite = Sprite.play(delta, currentSprite, spriteIdle);
            return;
        }


        super.move(Vector2D.multiply(direction, speed), delta);

        if (direction.getLength() != 0) {currentSprite = Sprite.play(delta, currentSprite, spriteRun);}
        else{currentSprite = Sprite.play(delta, currentSprite, spriteIdle);}

        if (direction.x > 0) {
            currentSprite.flipX(false);
        } else if (direction.x < 0) {
            currentSprite.flipX(true);
        }


        shooting.update(delta);

        if (MouseFacade.clicked(MouseButtons.left)){
            shooting.shoot(position, screenToLocal.apply(MouseFacade.getMousePos()));
        }
    }
    private java.util.function.UnaryOperator<Vector2D> screenToLocal = v -> v;

    public void setScreenToLocal(java.util.function.UnaryOperator<Vector2D> f) {
        screenToLocal = f;
    }

    public void forceMove(double delta){
        currentSprite = Sprite.play(delta, currentSprite, spriteRun);
        super.move(Vector2D.multiply(new Vector2D(1, 0), speed/1.5), delta);
    }

    private Vector2D getDirection(){
        Vector2D direction = new Vector2D(
            (InputFacade.pressed(KeyActions.moveRight) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveLeft) ? 1 : 0),
            (InputFacade.pressed(KeyActions.moveDown) ? 1 : 0) - (InputFacade.pressed(KeyActions.moveUp) ? 1 : 0)
        );
        direction.normalize();
        return direction;
    }
    public void forceWalk(double delta){
            position.x += 2;
            currentSprite = Sprite.play(delta, currentSprite, spriteRun);
    }

    public int getCash(){return cash;}

    public void collectCoins(Cash cash) {
        if (isDead() || cash == null || cash.isCollected()) {
            return;
        }

        int value = cash.getValue();
        if (value > 0) {
            this.cash += value;
            cash.collect();
        }
    }
    public int getMaxHp() {
        return this.maxHp;
    }

}
