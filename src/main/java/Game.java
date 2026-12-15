import java.lang.reflect.InvocationTargetException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import UiInterface.MainMenu;
import UiInterface.PauseMenu;
import graphics.RenderHandler;
import input.InputHandler;
import input.KeyActions;
import input.mouse.MouseHandler;
import game.*;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import utils.*;
import input.InputFacade;


public class Game {
    RenderHandler rh;

    LevelHandler lh;

    MainMenu menu;
    boolean started = false;

    PauseMenu pauseMenu;
    boolean paused = false;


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
        InputHandler.bindkey("ESCAPE", KeyActions.pause);

        menu = new MainMenu(this::start);
        rh.queue(menu);

        pauseMenu = new PauseMenu(this::resume, this::mainMenu);
    }

    public void run(){
        gameLoop();
    }
    public void start() {
            started = true;
    }
    public void resume(){
        rh.deQueue(pauseMenu);
        paused = false;
    }
    private void pause() {
    rh.queue(pauseMenu);
    paused = true;
    }
    private void mainMenu(){
        
    }

    private void update(double delta) {
    if (!started) {
        menu.update(delta);

        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();
    } else {
        if (menu != null) {
            rh.deQueue(menu);
            menu = null;
        }

        if (paused) {
            if (InputFacade.justpressed(KeyActions.pause)) resume();
            else pauseMenu.update(delta);

            InputHandler.takeSnapshot();
            MouseHandler.takeSnapshot();
        } else if (InputFacade.justpressed(KeyActions.pause)) {
            pause();

            InputHandler.takeSnapshot();   
            MouseHandler.takeSnapshot();
        } else {
            lh.update(delta);              
            }
        }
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
