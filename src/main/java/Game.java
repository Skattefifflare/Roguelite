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
    private RenderHandler rh;
    private LevelHandler lh;
    private MainMenu menu;
    private boolean started = false;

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
        
        lh = new LevelHandler(rh, this::openMainMenu);
        pauseMenu = new PauseMenu(this::resume, this::mainMenu);
       
        InputHandler.bindkey("ESCAPE", KeyActions.pause);

        openMainMenu();
        
    }

    public void run() {
        gameLoop();
    }

    public void start() {
        if (menu != null) {
            rh.dequeue(menu);
            menu = null;
        }
        lh.startNewRun();
        started = true;
    }
    public void resume(){
        rh.dequeue(pauseMenu);
        paused = false;
    }
    private void pause() {
    rh.queue(pauseMenu);
    paused = true;
    }
    private void mainMenu() {
    rh.dequeue(pauseMenu);
    paused = false;
    started = false;
    if (menu != null) {
        rh.dequeue(menu);
    }
    menu = new MainMenu(this::resumeLevel, this::start);
    rh.queue(menu);
}

private void resumeLevel() {
    if (menu != null) {
        rh.dequeue(menu);
        menu = null;
    }
    started = true;
    }
    public void openMainMenu(){
        started = false;
        if (menu == null) {
            menu = new MainMenu(this::start);
            rh.queue(menu);
        }
    }


    private void update(double delta) {
        InputHandler.takeSnapshot();
        MouseHandler.takeSnapshot();

    if (!started) {
        menu.update(delta);

    } else {
        if (menu != null) {
            rh.dequeue(menu);
            menu = null;
        }

        if (paused) {
            if (InputFacade.justpressed(KeyActions.pause)) resume();
            else pauseMenu.update(delta);

        } else if (InputFacade.justpressed(KeyActions.pause)) {
            pause();

        } else {
            lh.update(delta);              
            }
        }
    }

    private void draw() {
        rh.draw();
    }

    private void gameLoop() {
        long last = System.nanoTime();
        while (true) {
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