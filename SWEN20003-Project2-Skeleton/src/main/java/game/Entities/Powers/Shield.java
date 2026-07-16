package game.Entities.Powers;

import bagel.Image;
import game.Entities.PlayerShip;
import game.GameModes.Invincible;
import game.Info.Drawing;

import java.util.Properties;

public class Shield extends Powerups{

    public Shield(Properties gameProps, int numberOfWaves, int numberOfEntities) {
        super(new Drawing(new Image(gameProps.getProperty("powerup.shield.image")),
                            Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".posX")), -14.0),
                Integer.parseInt(gameProps.getProperty("wave."+numberOfWaves+".powerup."+numberOfEntities+".arrivalTime")),
                Integer.parseInt(gameProps.getProperty("powerup.shield.movementSpeed")),
                Integer.parseInt(gameProps.getProperty("score.gotPowerup")),
                Integer.parseInt(gameProps.getProperty("powerup.shield.duration")),
                numberOfWaves);
    }
    public Shield(Properties gameProps){
        super(new Image(gameProps.getProperty("powerup.shield.image")),
                Integer.parseInt(gameProps.getProperty("powerup.shield.duration")));

    }
    public void checkDuration(int frame, Invincible invincible, boolean shield){
        if(frame > getActivateFrame() + getDuration()){
            if(shield){
                invincible.offShieldEffect();
            }
            else{
                invincible.offTempShieldEffect();
            }
            deactivate();
        }
    }
    public void setInvincible(Invincible invincible){
        invincible.setShieldEffect();
    }
    public void turnOff(Invincible invincible){
        invincible.offShieldEffect();
    }
}
