package game.Info;

import bagel.Image;

import java.util.Properties;

public class PlayerLives {
    private Drawing image;
    private int initLives;
    private int lives;
    private int livesGap;
    private String[] livesPosition;

    public PlayerLives(Properties gameProps){
        livesPosition = gameProps.getProperty("playerLives.startPosition").split(",");
        this.image = new Drawing(new Image(gameProps.getProperty("playerLives.image")),
                                Double.parseDouble(livesPosition[0]),
                                Double.parseDouble(livesPosition[1]));
        this.initLives = Integer.parseInt(gameProps.getProperty("player.initialLives"));
        this.lives = initLives;
        this.livesGap = Integer.parseInt(gameProps.getProperty("playerLives.gap"));
    }

    public int getLivesGap() {
        return livesGap;
    }
    public int getInitLives() {
        return initLives;
    }
    public Drawing getDrawing(){return image;}
    public int getLives() {
        return lives;
    }
    public void increment(){lives++;}
    public void decrement(){
        lives--;
    }
    public boolean checkNoLives(){
        return lives == 0;
    }
}
