package UiInterface;

public class PauseMenu extends Menu {

    public PauseMenu(Runnable onResume, Runnable onMainMenu) {
        super();
        
        TextButton resume = makeButton("Resume", "buttonsketch", onResume);
        TextButton mainMenu =  makeButton("Main Menu", "buttonsketch", onMainMenu);
        TextButton quit =  makeButton("Quit", "buttonsketch", () -> System.exit(0));

        addChild(resume);
        addChild(mainMenu);
        addChild(quit);    

        centerButtons();
    }
}