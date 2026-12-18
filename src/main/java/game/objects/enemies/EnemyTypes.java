package game.objects.enemies;

public enum EnemyTypes {
    janitor(Janitor.class),
    nerd(Nerd.class);

    private final Class<? extends Enemy> type;

    EnemyTypes(Class<? extends Enemy> type) {
        this.type = type;
    }

    public Class<? extends Enemy> getType() {
        return type;
    }
}
