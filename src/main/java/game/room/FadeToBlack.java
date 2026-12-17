package game.room;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.List;

import game.GameObject;
import graphics.Texture;
import utils.ScreenSize;
import utils.Vector2D;

public class FadeToBlack extends GameObject {
    private enum State { IDLE, FADING_OUT, HOLD, FADING_IN }

    private final BufferedImage pixel = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
    private final Texture   texture;
    
    private final double    duration;
    private State           state = State.IDLE;
    private double          progress;
    private Runnable        process;

    public FadeToBlack(double duration) {
        super(Vector2D.zero(), Vector2D.one());
        
        this.duration = duration;
        
        texture = new Texture(
            pixel, 
            Color.white, 
            Vector2D.zero(),
            new Vector2D(ScreenSize.getWidth(), ScreenSize.getHeight()), 
            Vector2D.zero()
        );
        setAlpha(0);
    }

    public void start(Runnable loadingProcess) {
        if (state != State.IDLE) return;
        this.process = loadingProcess;
        progress = 0;
        state = State.FADING_OUT;
    }

    public boolean isIdle() { return state == State.IDLE; }

    public void update(double delta) {
        switch (state) {
            case FADING_OUT -> {
                progress = Math.min(1, progress + delta / duration);
                setAlpha(progress);
                if (progress >= 1) state = State.HOLD;
            }
            case HOLD -> { // a fully black frame has been rendered by now, so the load can block safely
                if (process != null) process.run();
                process = null;
                progress = 0;
                state = State.FADING_IN;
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
        pixel.setRGB(0, 0, ((int) Math.round(a * 255)) << 24);
    }

    @Override
    protected void queueTextures(List<Texture> out) {
        if (state != State.IDLE) out.add(texture);
    }
}
