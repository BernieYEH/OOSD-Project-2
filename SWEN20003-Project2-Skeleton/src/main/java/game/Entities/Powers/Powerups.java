package game.Entities.Powers;

import bagel.util.Point;
import game.Entities.PlayerShip;
import game.GameModes.Invincible;
import game.Info.Drawing;
import game.Info.Wave;

import java.util.Properties;

public class Powerups {
    private Drawing image;
    private bagel.Image tempImage;
    private int initArrivalTime;
    private int arrivalTime;
    private double moveSpeed;
    private int initMoveSpeed;
    private int powScore;
    private boolean alive = false;
    private boolean hasAlived = false;
    private boolean activate = false;
    private int activateFrame;
    private int duration;
    private int appearWave;

    public Powerups(Drawing image, int arrivalTime, int moveSpeed,
                    int powScore, int appearWave){
        this.image = image;
        initArrivalTime = arrivalTime;
        this.moveSpeed = moveSpeed;
        this.initMoveSpeed = moveSpeed;
        this.powScore = powScore;
        this.appearWave = appearWave;
    }
    public Powerups(Drawing image, int arrivalTime, int moveSpeed,
                    int powScore, int duration, int appearWave){
        this.image = image;
        initArrivalTime = arrivalTime;
        this.moveSpeed = moveSpeed;
        this.initMoveSpeed = moveSpeed;
        this.powScore = powScore;
        this.duration = duration;
        this.appearWave = appearWave;
    }
    public Powerups(bagel.Image image, int duration){
        tempImage = image;
        this.duration = duration;
    }

    public boolean getActivate() {
        return activate;
    }
    public int getAppearWave(){return appearWave;}
    public void activate(){
        activate = true;
    }
    public void deactivate(){
        activate = false;
    }
    public bagel.Image getImage(){return image.getImage();}
    public int getPowScore() {return powScore;}
    public int getActivateFrame(){return activateFrame;}
    public boolean getAlive(){return alive;}
    public Drawing getDrawing(){return image;}
    public int getDuration() {return duration;}
    public int getInitMoveSpeed() {
        return initMoveSpeed;
    }
    public void setDead(){alive = false;}
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public void setMoveSpeed(double moveSpeed) {
        this.moveSpeed = moveSpeed;
    }
    public void moveDown(){image.getPos().setPosYDown(moveSpeed);}
    public boolean getHasAlived(){return hasAlived;}
    public void setActivateFrame(int frame){
        activateFrame = frame;
    }
    public void appearance(int frame, Wave wave){
        if(arrivalTime <= 0 && wave.getCurrentWave() == appearWave){
            alive = true;
            hasAlived = true;
        }
        else{
            updateArrivalTime(frame);
        }
    }
    public Point getPoint(){return new Point(image.getPos().getPosX(), image.getPos().getPosY());}
    public void updateArrivalTime(int currentFrame){
        arrivalTime = initArrivalTime - currentFrame;
    }
    public void checkDuration(int frame, PlayerShip player){}
    public void checkDuration(int frame, Invincible invincible){}
    public void offScreen(int windowHeight){
        if(image.getPos().getPosY() > windowHeight){
            setDead();
        }
    }

}
