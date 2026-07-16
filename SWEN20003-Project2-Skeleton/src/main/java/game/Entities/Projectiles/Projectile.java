package game.Entities.Projectiles;

import bagel.util.Point;
import game.Entities.Enemies.ShootingEnemy;
import game.GameModes.SpeedUpDown;
import game.Info.Drawing;

public class Projectile {
    private Drawing image;
    private int initMoveSpeed;
    private double moveSpeed;
    private boolean alive;

    public Projectile(Drawing image, int initMoveSpeed, SpeedUpDown speed){
        this.image = image;
        this.initMoveSpeed = initMoveSpeed;
        this.moveSpeed = initMoveSpeed;
        //Unique for projectiles, as it is created during the game
        if(speed.activate){
            if(speed.getTimeScale() < 0){
                moveSpeed = initMoveSpeed*(1.0/(-speed.getTimeScale()));
            }
            else{
                moveSpeed = initMoveSpeed*speed.getTimeScale();
            }
        }
        alive = true;
    }

    public bagel.Image getImage(){
        return image.getImage();
    }
    public Drawing getDrawing(){
        return image;
    }
    public Point getPoint(){
        return new Point(image.getPos().getPosX(),
                image.getPos().getPosY());
    }
    public boolean getAlive(){
        return alive;
    }
    public int getInitMoveSpeed() {
        return initMoveSpeed;
    }

    public void setDead(){
        alive = false;
    }
    public void setMoveSpeed(double moveSpeed){
        this.moveSpeed = moveSpeed;
    }
    public void move(boolean enemyPro){
        if(enemyPro){
            image.getPos().setPosYDown(moveSpeed);
        }
        else{
            image.getPos().setPosYUp(moveSpeed);
        }
    }
}
