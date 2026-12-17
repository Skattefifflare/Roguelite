package UiInterface;

public class PauseMenu extends Menu {

    public PauseMenu(Runnable onResume, Runnable onMainMenu) {
        super();
        
        TextButton resume = createButton("Resume", "buttonsketch", onResume);
        TextButton mainMenu =  createButton("Main Menu", "buttonsketch", onMainMenu);
        TextButton quit =  createButton("Quit", "buttonsketch", () -> System.exit(0));

        addChild(resume);
        addChild(mainMenu);
        addChild(quit);    

        centerButtons();
    }
}