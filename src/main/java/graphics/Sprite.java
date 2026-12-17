package graphics;
import java.awt.Rectangle;
 
public class Sprite extends Texture {
    private final double frameTime;     //seconds per frame
    private final int    frames;
    private double       elapsed;
 
    public boolean loop = true; //stays on last frame if false
 
    public Sprite(String filePath, int frameWidth, int frames, double frameTime) {
        super(filePath);
        
        if (frames < 1 || frameTime <= 0)
            throw new IllegalArgumentException("frames and frameTime must be positive: " + filePath);
        if (frameWidth * frames > image.getWidth())
            throw new IllegalArgumentException(filePath + ": " + frames + " frames of " + frameWidth
                    + " px do not fit in a sheet that is" + image.getWidth() + " px wide");
            
        this.src = new Rectangle(0, 0, frameWidth, image.getHeight());
        this.frames = frames;
        this.frameTime = frameTime;
    }
 
    public void update(double delta) {
        elapsed += delta;
        int n = (int) (elapsed / frameTime);
        src.x = (loop ? n % frames : Math.min(n, frames - 1)) * src.width;
    }
 
    public void reset() {
        elapsed = 0;
        src.x = 0;
    }
 
    public double elapsed()       { return elapsed; } 
    public boolean finishedOnce() { return elapsed >= frameTime * frames; }
    public double duration()      { return frameTime * frames; }
 
    /** use this for game objects that switch between sprites */
    public static Sprite play(double delta, Sprite current, Sprite next) {
        if (next != null && next != current) {
            current.reset();
            current = next;
        }
        current.update(delta);
        return current;
    }
}
