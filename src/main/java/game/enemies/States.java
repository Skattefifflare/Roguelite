package game.enemies;

import game.GameObject;


//Interface för alla states en Enemy kan ha.
// en konkret subklass av Enemy definierar själv vilka States den har,
// och även vilka states som kan övergå till vilka.
interface EnemyState{
    default void startState(Enemy e){}
    boolean update( Enemy e, double delta);
    default void endState(Enemy e){}
}
//en enum för alla animationer en fiende ska kunna göra.
// vissa fiender kanske kommer ha andra animationer eller inte kunna göra
// dessa. Hantera då saknade animationer i Enemy med en error, eller dela upp
// till flera enums för olika sorters fiender.
enum EnemyAnimation {idle, run, attack}

//Du kommer kanske upptäcka att vissa states behöver fler metoder än
// start, update och end.
// lägg isåfall till de metoderna till den konkreta state-klassen och
// skapa kanske ett minimalt interface för alla fiender som kan använda det statet.
class ChaseState implements EnemyState{
    @Override
    public void startState(Enemy e){
        //Enemy behöver public metoder som tillåter state att påverka den,
        // exempelvis en metod play för att ändra Sprite.
        // Spriteklassen behöver också ändras så att den skickar ut en signal när
        // en hel loop av en animation har kört. (kommer vara användbart för
        // att veta när attacker ska vara klara)
        e.play(EnemyAnimation.run);
    }
    @Override
    public boolean update(Enemy e, double delta){
        //här flyttar du in logiken från Janitor som följer spelaren.
        //för Nerd skapar du ett annat interface FleeState.
        // detta tillåter oss att byta beteenden som moduler mellan fiendetyper
    }
}
