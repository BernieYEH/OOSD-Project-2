package game.GameModes;

public class DevModeControl {
    public boolean activate = false;
    public DevModeControl(){}
    public boolean getActivate(){return activate;}
    public void activation(){
        activate = true;
    }
    public void turnOff(){
        activate = false;
    }
}
