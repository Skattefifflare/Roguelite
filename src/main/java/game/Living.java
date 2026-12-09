package game;
import utils.Vector2D;
import geometry.AABB;

public abstract class Living extends Entity {
    protected int hp;
    public int getHp(){return hp;}
    protected int hpMax;
    public int gethpMax(){return hpMax;}

    public Living(Vector2D position,Vector2D scale,AABB hitbox, int hp){
        super(position,scale,hitbox);
        this.hp = hpMax = hp;
    }
    public void damage(double damage){hp -= damage; if (hp <= 0) die();}
    public boolean isDead(){return hp < 0 ? true : false;}

    public void die(){System.out.println("RIP");} //overridea i subklass
}
