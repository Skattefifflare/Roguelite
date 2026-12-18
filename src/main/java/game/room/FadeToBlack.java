package game.room;

import java.awt.Color;
import java.awt.image.BufferedImage;

import game.objects.GameObject;
import graphics.Texture;
import utils.Vector2D;
import utils.Viewport;

public final class FadeToBlack extends GameObject {
    private enum State { IDLE, FADING_OUT, HOLD, FADING_IN }

    private final Texture texture;
    private final double  duration;
    private State         state = State.IDLE;
    private double        progress;
    private Runnable      process;

    public FadeToBlack(double duration) {
        super(Vector2D.zero());
        this.duration = duration;

        var pixel = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        pixel.setRGB(0, 0, 0xFF000000);                       // opaque black; fading is done with the colour's alpha

        texture = new Texture(pixel);
        texture.scale = new Vector2D(Viewport.WIDTH, Viewport.HEIGHT);
        addTexture("fade", texture);
        setAlpha(0);
    }

    public void start(Runnable loadingProcess) {
        if (state != State.IDLE) return;
        process = loadingProcess;
        progress = 0;
        state = State.FADING_OUT;
    }

    public boolean isIdle() { return state == State.IDLE; }

    public void reset() {
        state = State.IDLE;
        process = null;
        progress = 0;
        setAlpha(0);
    }

    public void update(double delta) {
        switch (state) {
            case FADING_OUT -> {
                progress = Math.min(1, progress + delta / duration);
                setAlpha(progress);
                if (progress >= 1) state = State.HOLD;
            }
            case HOLD -> {
                var p = process;
                process = null;
                progress = 0;
                state = State.FADING_IN;
                if (p != null) p.run();
            }
            case FADING_IN -> {
                progress = Math.min(1, progress + delta / duration);
                setAlpha(1 - progress);
                if (progress >= 1) state = State.IDLE;
            }
            default -> {}
        }
    }

    private void setAlpha(double a) {
        texture.color = new Color(255, 255, 255, (int) Math.round(a * 255));   // white = no tint; renderer skips alpha 0
    }
}
