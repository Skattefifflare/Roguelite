package graphics;


import game.Elevator;
import graphics.text.FontSizes;
import graphics.text.TextHandler;
import java.awt.Color;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import utils.Vector2D;

public class ElevatorView {

    public record StatsField(Texture title, Texture value){
        public StatsField withValue(Texture newValue){
            return new StatsField(this.title, newValue);
        }
    }

    private final Elevator elevator;
    private final String fontName;
    private final FontSizes size;
    private final Color titleColor;
    private final Color valueColor;

    private final Map<String, StatsField> titles = new LinkedHashMap<>();
    private final Map<String, String> lastValues = new HashMap<>();

    public ElevatorView(Elevator elevator, String fontName, FontSizes size, Color titleColor, Color valueColor ){
        this.elevator = elevator;
        this.fontName = fontName;
        this.size = size;
        this.titleColor = titleColor;
        this.valueColor = valueColor;


        addField("TotalTime", "TOTAL TIME: ", "0");
        addField("TotalKills", "TOTAL KILLS:", "0");
        addField("FloorTime", "LATEST FLOOR TIME: ", "0.0");
        addField("FloorKills", "LATEST FLOOR KILLS: ", "0");

    }


    private void addField(String key, String titleText, String initialValue){
        Texture titleTexture = TextHandler.createTextTexture(titleText,fontName,size,titleColor);
        Texture valueTexture = TextHandler.createTextTexture(initialValue,fontName,size,titleColor);
        titles.put(key,new StatsField(titleTexture,valueTexture));
        lastValues.put(key,initialValue);
    }

    private void updateValues(String key, String newValuetext){
        String previousValue = lastValues.get(key);
        if(newValuetext.equals(previousValue)) {
            return;
        }
        lastValues.put(key, newValuetext);
        StatsField current = titles.get(key);
        if (current != null) {
            Texture newValueTexture = TextHandler.createTextTexture(newValuetext,fontName,size,valueColor);
            titles.put(key, current.withValue(newValueTexture));
        }
    }
    public void update (){
        var floor = elevator.getFloorStats();
        var total = elevator.getTotalStats();

        updateValues("TotalTime", String.format("%.1fs", total.time()));
        updateValues("TotalKills", Integer.toString(total.enemiesKilled()));
        updateValues("FloorTime", String.format("%.1fs", floor.time()));
        updateValues("FloorKills",Integer.toString(floor.enemiesKilled()));

    }

    public void queueTextures(List<Texture> out) {
        double titleX = 50;
        double valueX = 260;
        double y = 100;
        double rowHeight = 35;

        for (StatsField field : titles.values()) {
            field.title().offset = new Vector2D(titleX, y);
            field.value().offset = new Vector2D(valueX, y);

            out.add(field.title());
            out.add(field.value());

            y += rowHeight;
        }
    }

}
