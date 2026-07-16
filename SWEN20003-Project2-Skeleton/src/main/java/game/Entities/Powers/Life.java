package game.Entities.Powers;

import bagel.Image;
import game.Info.Drawing;
import game.Info.PlayerLives;

import java.util.Properties;

public class Life extends Powerups{
    public Life(Properties gameProps, int numberOfWaves, int numberOfEntities) {
        super(new Drawing(new Image(gameProps.getProperty("powerup.life.image")),
                    Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".posX")), -8.0),
                Integer.parseInt(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".arrivalTime")),
                Integer.parseInt(gameProps.getProperty("powerup.life.movementSpeed")),
                Integer.parseInt(gameProps.getProperty("score.gotPowerup")), numberOfWaves);
    }
    public void incrementLife(PlayerLives life){
        if(life.getLives() + 1 <= life.getInitLives()){
            life.increment();
        }
    }
}
