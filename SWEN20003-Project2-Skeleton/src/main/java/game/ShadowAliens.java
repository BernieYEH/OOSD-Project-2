package game;

import bagel.AbstractGame;

import bagel.*;
import bagel.Input;
import game.Entities.PlayerShip;
import game.Screens.BattleScreen;
import game.Screens.EndScreens.LoseState;
import game.Screens.EndScreens.WinState;
import game.Screens.StartScreen;

import java.lang.*;

import java.util.Properties;


/**
 * Main game class that manages initialising the screens and game objects
 */
public class ShadowAliens extends AbstractGame {
    private static Properties gameProps;
    public static int screenWidth;
    public static int screenHeight;
    private PlayerShip player;
    private enum GameScreen{
        START,
        BATTLE,
        WIN,
        LOSE
    }
    private GameScreen currentScreen;
    private StartScreen start;
    private BattleScreen battle;
    private WinState win;
    private LoseState lose;

    private String[] backgroundColourValues;

    public ShadowAliens(Properties gameProps) {
        super(Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                "Shadow Aliens");
        ShadowAliens.gameProps = gameProps;
        backgroundColourValues = gameProps.getProperty("background.colour").split(",");
        Window.setClearColour(Double.parseDouble(backgroundColourValues[0]),
                            Double.parseDouble(backgroundColourValues[1]),
                            Double.parseDouble(backgroundColourValues[2]));

        screenWidth = Integer.parseInt(gameProps.getProperty("window.width"));
        screenHeight = Integer.parseInt(gameProps.getProperty("window.height"));

        player = new PlayerShip(gameProps);
        currentScreen = GameScreen.START;
        start = new StartScreen(gameProps, player);
        battle = new BattleScreen(gameProps, player);
        win = new WinState(gameProps);
        lose = new LoseState(gameProps);
    }

    /**
     * Run and render the next frame.
     * @param input The current mouse/keyboard input.
     */
    @Override
    protected void update(Input input) {
        player.getDrawing().draw(player.getImage(), player.getDrawing().getPos(), false);
        if(!battle.getPause()){
            if(input.isDown(Keys.A)){
                player.moveLeft();
            }
            else if(input.isDown(Keys.D)){
                player.moveRight(screenWidth);
            }
        }
        //Switch screens
        switch (currentScreen){
            case START:
                if(input.wasPressed(Keys.SPACE)){
                    currentScreen = GameScreen.BATTLE;
                    player = new PlayerShip(gameProps);
                    battle = new BattleScreen(gameProps, player);
                }
                start.update(gameProps, input);
                break;
            case BATTLE:
                if(battle.getLives().getLives() == 0){
                    currentScreen = GameScreen.LOSE;
                }
                if(input.wasPressed(Keys.R)){
                    currentScreen = GameScreen.START;
                    player = new PlayerShip(gameProps);
                    start = new StartScreen(gameProps, player);
                }
                if(battle.getWave().getGameFinished()){
                    currentScreen = GameScreen.WIN;
                }
                battle.update(gameProps, input);
                break;
            case WIN:
                if(input.wasPressed(Keys.SPACE)){
                    player = new PlayerShip(gameProps);
                    battle = new BattleScreen(gameProps, player);
                    currentScreen = GameScreen.BATTLE;
                }
                win.update(gameProps, input);
                break;
            case LOSE:
                if(input.wasPressed(Keys.SPACE)){
                    player = new PlayerShip(gameProps);
                    battle = new BattleScreen(gameProps, player);
                    currentScreen = GameScreen.BATTLE;
                }
                lose.update(gameProps, input);
                break;
        }
    }

    public static void main(String[] args) {
        Properties gameProps = IOUtils.readPropertiesFile(System.getProperty("gameData", "gameData.properties"));
        ShadowAliens game = new ShadowAliens(gameProps);
        game.run();
    }
}
