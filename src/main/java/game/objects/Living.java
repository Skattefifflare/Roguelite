package game.objects;
import utils.Vector2D;
import game.shooting.Team;

public class Living extends GameObject {
    protected int hp;
    public int getHp(){return hp;}
    protected int hpMax;
    public int gethpMax(){return hpMax;}
    private Team team;

    public Living(Vector2D position, Team team, int hp){
        super(position);
        this.team = team;
    }

    public void damage(double damage){hp -= damage; if (hp <= 0) die();}
    public boolean isDead(){return hp <= 0;}

    public void die(){System.out.println("RIP");} //overridea i subklass

    public Team getTeam(){ return this.team;}

}
