package game.projectile;

import game.GameObject;
import game.Player;
import graphics.ImageLoader;
import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import utils.Vector2D;

import java.awt.*;
import java.util.List;

public class CoinView extends GameObject {
    private final Player player;
    private final Texture coinIcon;
    private int lastCoins;
    private Texture text;

    public CoinView(Player player) {
        super(new Vector2D(16, 16), new Vector2D(5, 5));
        this.player = player;
        coinIcon = ImageLoader.loadTexture("coin2");
        coinIcon.offset = new Vector2D(-660, 47);
        coinIcon.scale = new Vector2D(0.007,0.008);

        updateCoin(player.getCoins());
    }
    private void updateCoin(int coins) {
        lastCoins = coins;
        String countCoin = String.format("%02d", coins);
        text = TextHandler.createTextTexture(
                countCoin, "MinecraftSeven", FontSizes.medium, Color.WHITE
        );
        this.text.scale = new Vector2D(0.5, 0.5);
        this.text.offset.y = 40;
    }
    @Override
    protected void queueTextures(List<Texture> out) {
        int currentCoins = player.getCoins();
        if (currentCoins != lastCoins) {
            updateCoin(currentCoins);
        }
        out.add(text);
        out.add(coinIcon);
    }
}
