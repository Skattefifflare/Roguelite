package UiInterface;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.List;

import graphics.Texture;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import utils.Vector2D;

public class TextButton extends MenuButton {
    Texture startText;
    public TextButton(Vector2D pos, Vector2D scale, String label, String textureName) {
            super(pos, scale, textureName);

            startText = TextHandler.createTextTexture(label, "MinecraftSeven", FontSizes.large, Color.BLACK);
            startText.offset = new Vector2D(
                (getWidth() - startText.image.getWidth()) / 2.0,
                (getHeight() - startText.image.getHeight()) / 2.0
            );
   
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
            out.add(texture);
            out.add(startText); 
        }
}