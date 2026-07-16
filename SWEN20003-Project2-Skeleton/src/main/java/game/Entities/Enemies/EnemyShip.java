package game.Entities.Enemies;

import bagel.Image;
import bagel.util.Point;
import game.Info.Drawing;
import game.Info.Position;
import game.Info.Wave;

import java.util.Properties;

public class EnemyShip {
    private Drawing image;
    private int initArrivalTime;
    private int arrivalTime;
    private double moveSpeed;
    private int initMoveSpeed;
    private int enemyShipScore;
    private int appearWave;
    private boolean alive = false;
    private boolean hasAlived = false;

    //Constructor
    public EnemyShip(Drawing image, int enemyShipScore, Properties gameProps, int numberOfWaves, int numberOfEntities){
        this.image = image;
        this.appearWave = numberOfWaves;
        this.enemyShipScore = enemyShipScore;
        this.initArrivalTime = Integer.parseInt(gameProps.getProperty("wave."+numberOfWaves+".enemy."+numberOfEntities+".arrivalTime"));
        this.arrivalTime = initArrivalTime;
        this.initMoveSpeed = Integer.parseInt(gameProps.getProperty("wave."+numberOfWaves+".enemy."+numberOfEntities+".movementSpeed"));
        this.moveSpeed = initMoveSpeed;
    }

    public Position getPosition(){
        return image.getPos();
    }
    public bagel.Image getImage(){return image.getImage();}
    public Point getPoint(){return new Point(image.getPos().getPosX(),
                                            image.getPos().getPosY());}
    public int getInitArrivalTime(){
        return initArrivalTime;
    }
    public double getInitMoveSpeed(){
        return initMoveSpeed;
    }
    public boolean getAlive(){
        return alive;
    }
    public Drawing getDrawing(){return image;}
    public int getEnemyShipScore(){return enemyShipScore;}
    public int getAppearWave() {return appearWave;}
    public double getMoveSpeed() {return moveSpeed;}
    public void setMoveSpeed(double moveSpeed) {
        this.moveSpeed = moveSpeed;
    }
    public void setDead(){alive = false;}
    public boolean getHasAlived(){return hasAlived;}
    public void moveDown(){
        image.getPos().setPosYDown(moveSpeed);
    }

    public void appear(int frame, Wave waveNumber){
        if(arrivalTime <= 0 && appearWave == waveNumber.getCurrentWave()){
            hasAlived = true;
            alive = true;
        }
        else{
            updateArrivalTime(frame);
        }
    }

    public void offScreen(int windowHeight){
        if(image.getPos().getPosY() - 28.0 > windowHeight){
            alive = false;
        }
    }
    //In battle screen, do if(arrivalTime == 0)
    //For the frame count when timeScale > 0:
    //do updateArrivalTime(frame + frameBuffer.getFrameBuffer2())
    public void updateArrivalTime(int currentFrame){
        arrivalTime = initArrivalTime - currentFrame;
    }
}
