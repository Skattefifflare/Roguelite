import java.lang.reflect.InvocationTargetException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import graphics.RenderHandler;
import game.*;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import utils.*;


public class Game {
    RenderHandler rh;

    LevelHandler lh;

    public Game() throws InterruptedException, InvocationTargetException {
        System.setProperty("sun.java2d.opengl", "false");
        System.setProperty("sun.java2d.d3d", "false");
        
        SwingUtilities.invokeAndWait(() -> {
            JFrame window = new JFrame("Måndag");

            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setUndecorated(true);
            

            rh = new RenderHandler();
            window.add(rh.getPanel());
            
            GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
            gd.setFullScreenWindow(window);

            ScreenSize.init(gd);
        });
        
        lh = new LevelHandler(rh);
    }
    public void run(){
        gameLoop();
    }

    private void update(double delta) {
        lh.update(delta);
    }
    private void draw(){
        rh.draw();
    }

    private void gameLoop() {
        long last = System.nanoTime();
        while(true) {
            long now = System.nanoTime();
            double delta = (now - last) / 1_000_000_000.0;
            last = now;
            update(delta);
            draw();

            try {
                Thread.sleep(8);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
