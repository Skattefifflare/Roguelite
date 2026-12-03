package game.projectile;

public class Bullet {
    //Inherit from Actor, updateable or something similar
    // get a pos, vel from that same place
    private boolean active;
    //private List IEffect effects = new ArrayList();


    public Bullet(){
        //super constructor 
        this.active = false;
    }

    public void activate(){
        //set position
        // set velocity
        this.active =  true;
    }

    public void update(){
        if(!active) return;
    }

    public void deactivate(){
        active = false;
    }

    public boolean isActive(){
        return active;
    }
}