package game.Entities.Powers;

import bagel.Image;
import game.Entities.PlayerShip;
import game.GameModes.SpeedUpDown;
import game.Info.Drawing;

import java.util.Properties;

public class Engine extends Powerups{
    private double initMoveSpeed;
    private int speedFactor = 2;
    public Engine(Properties gameProps, int numberOfWaves, int numberOfEntities) {
        super(new Drawing(new Image(gameProps.getProperty("powerup.engine.image")),
                Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".posX")), -14.0),
                Integer.parseInt(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".arrivalTime")),
                Integer.parseInt(gameProps.getProperty("powerup.engine.movementSpeed")),
                Integer.parseInt(gameProps.getProperty("score.gotPowerup")),
                Integer.parseInt(gameProps.getProperty("powerup.engine.duration")), numberOfWaves);
    }

    public void increaseMoveSpeed(PlayerShip player){
        initMoveSpeed = player.getMoveSpeed();
        player.setMoveSpeed(player.getMoveSpeed()*speedFactor);
    }

    public void checkDuration(int frame, PlayerShip player){
        if(frame > getActivateFrame() + getDuration()){
            player.setMoveSpeed(initMoveSpeed);
            deactivate();
        }
    }
}
