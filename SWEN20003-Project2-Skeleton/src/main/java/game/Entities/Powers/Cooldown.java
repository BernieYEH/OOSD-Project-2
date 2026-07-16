package game.Entities.Powers;

import bagel.Image;
import game.Entities.PlayerShip;
import game.Info.Drawing;

import java.util.Properties;

public class Cooldown extends Powerups{
    private int initShootCd;
    private int speedFactor = 3;
    public Cooldown(Properties gameProps, int numberOfWaves, int numberOfEntities) {
        super(new Drawing(new Image(gameProps.getProperty("powerup.cooldown.image")),
                        Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".posX")), -14.0),
                Integer.parseInt(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".arrivalTime")),
                Integer.parseInt(gameProps.getProperty("powerup.cooldown.movementSpeed")),
                Integer.parseInt(gameProps.getProperty("score.gotPowerup")),
                Integer.parseInt(gameProps.getProperty("powerup.cooldown.duration")),
                numberOfWaves);
    }
    public void reduce(PlayerShip player){
        initShootCd = player.getShootCd();
        player.setShootCd(player.getShootCd()/speedFactor);
    }

    public void checkDuration(int frame, PlayerShip player){
        if(frame > getActivateFrame() + getDuration()){
            player.setShootCd(initShootCd);
            deactivate();
        }
    }
}
