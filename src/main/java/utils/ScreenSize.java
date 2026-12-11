package utils;
import java.awt.DisplayMode;
import java.awt.GraphicsDevice;

public class ScreenSize{

    private static int WIDTH;
    private static int HEIGHT;
    public static int getWidth(){return WIDTH;}
    public static int getHeight(){return HEIGHT;}

    public static void init(GraphicsDevice gd){
        DisplayMode dm = gd.getDisplayMode();
        WIDTH = dm.getWidth();
        HEIGHT = dm.getHeight();
    }
    
}
