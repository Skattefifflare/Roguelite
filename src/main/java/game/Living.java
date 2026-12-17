package game;
import game.projectile.Team;
import geometry.AABB;
import utils.Vector2D;

public abstract class Living extends Entity {
    protected int hp;
    public int getHp(){return hp;}
    protected int hpMax;
    public int gethpMax(){return hpMax;}
    private Team team;
    private final AABB box;

    public Living(Vector2D position,Vector2D scale,AABB hitbox, int hp, Team team){
        super(position,scale,hitbox);
        this.box = hitbox;
        this.hp = hpMax = hp;
        this.team = team;
    }
    public void damage(double damage){hp -= damage; if (hp <= 0) die();}
    public boolean isDead(){return hp < 0 ? true : false;}

    public void die(){System.out.println("RIP");} //overridea i subklass

    public Team getTeam(){ return this.team;}

    @Override
    public AABB getHitBox() {
        return box;
    }
}
