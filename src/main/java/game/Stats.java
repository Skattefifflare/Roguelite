package game;

public class Stats  {
    private double  floorTimer;
    public  double  getFloortimer() {return floorTimer;}
    private int     floorEnemiesKilled;
    public  int     getFloorEnemiesKilled(){return floorEnemiesKilled;}
    private int     roomEnemiesKilled;
    private double  roomTimer;
    private int     totalEnemiesKilled;
    public  int     getTotalEnemiesKilled(){return totalEnemiesKilled;}
    private double  totalTimer;
    public  double  getTotalTime(){return totalTimer;}
    private int     coins;
    public  int     getCoins() {return coins;}

    public void update(double delta){
        floorTimer += delta;
        totalTimer += delta;
    }

    public void kill() {addKills(1);}

    public void addKills(int count) {
        if (count <= 0) {return;}
        floorEnemiesKilled += count;
        totalEnemiesKilled += count;
    }

    public void resetFloor(){
        floorEnemiesKilled = 0;
        floorTimer = 0;
    }
    public void resetRun() {
        floorEnemiesKilled = totalEnemiesKilled = 0;
        floorTimer = totalTimer =0;
    }
}
