package game.GameModes;

import bagel.Image;
import game.Entities.PlayerShip;
import game.Entities.Powers.Shield;
import game.Info.Drawing;

public class Invincible extends DevModeControl{
    private bagel.Image image;
    private boolean invincible = false;
    private boolean tempShieldEffect = false;
    private boolean shieldEffect = false;
    public Invincible(bagel.Image image){
        this.image = image;
    }
    public Image getImage() {
        return image;
    }

    public boolean getInvincible(){return invincible;}
    public void setInvincible() {
        invincible = true;
    }
    public void turnOffInvincible(){
        invincible = false;
    }
    public boolean getShieldEffect(){return shieldEffect;}
    public void setShieldEffect(){
        shieldEffect = true;
    }
    public void offShieldEffect(){shieldEffect = false;}
    public boolean getTempShieldEffect(){return tempShieldEffect;}
    public void setTempShieldEffect(){
        tempShieldEffect = true;
    }
    public void offTempShieldEffect(){tempShieldEffect = false;}

}
