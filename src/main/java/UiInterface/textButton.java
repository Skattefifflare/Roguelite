package UiInterface;

import java.awt.Color;
import java.util.List;

import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import utils.Vector2D;

public class textButton extends MenuButton {
    Texture startText;
    public textButton(Vector2D localPos, Vector2D worldPos, Vector2D size, String label) {
            super(localPos, worldPos, size, "whitepixel");
            startText = TextHandler.createTextTexture(label, "MinecraftSeven", FontSizes.large, Color.RED);
        }
       
        @Override
        protected void onClick() {
            System.out.println("start");
        }

        @Override
        protected void whileHovered() {
        }
        @Override
        public void queueTextures(List<Texture> out) { 
            out.add(getTexture());
            out.add(startText); 
            
            
        }
}