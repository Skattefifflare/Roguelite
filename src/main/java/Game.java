import java.lang.reflect.InvocationTargetException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import graphics.RenderHandler;
import input.mouse.MouseHandler;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import input.keyboard.InputHandler;
import input.mouse.MouseFacade;
import game.GameHandler;

public class Game {
    private RenderHandler   rh;
    private GameHandler     gh;
    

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
        }); 
 
        InputHandler.init(rh.getPanel());
        MouseHandler.init(rh.getPanel());
        //MouseFacade.setViewTransform(rh::screenToView); 
         
        gh = new GameHandler(rh);      
    }
    
    private void update(double delta) {
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();

        gh.update(delta);
    }

    public void gameLoop() {
        final long target = 1_000_000_000L / 120;             // 120 fps
        long last = System.nanoTime();
        while (true) {
            long start = System.nanoTime();
            double delta = Math.min((start - last) / 1e9, 1.0 / 30);
            last = start;

            update(delta);
            rh.draw();

            long rest = target - (System.nanoTime() - start);
            if (rest > 0) {
                try { Thread.sleep(rest / 1_000_000, (int) (rest % 1_000_000)); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
            }
        }
    }
}
