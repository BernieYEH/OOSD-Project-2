package game.Entities;

import bagel.Image;
import bagel.util.Point;
import game.Entities.Enemies.EnemyShip;
import game.Entities.Enemies.ShootingEnemy;
import game.Entities.Powers.Powerups;
import game.Info.Drawing;

import java.util.Properties;

public class PlayerShip {
    private Drawing image;
    private double moveSpeed;
    private int initMoveSpeed;
    private int shootCd;
    private int countDownFrame;
    private int invincibleTime;
    private boolean power = false;
    private int gotHitScore;
    public PlayerShip(Properties gameProps){
        this.image = new Drawing(new Image(gameProps.getProperty("player.image")),
                Double.parseDouble(gameProps.getProperty("window.width"))/2,
                    Double.parseDouble(gameProps.getProperty("player.posY")));
        this.moveSpeed = Integer.parseInt(gameProps.getProperty("player.speed"));
        initMoveSpeed = Integer.parseInt(gameProps.getProperty("player.speed"));
        this.shootCd = Integer.parseInt(gameProps.getProperty("player.shootCooldown"));
        this.invincibleTime = Integer.parseInt(gameProps.getProperty("player.hitInvincibilityTime"));
        this.gotHitScore = Integer.parseInt(gameProps.getProperty("score.gotHit"));
        this.countDownFrame = -shootCd;
    }
    public int getGotHitScore(){return gotHitScore;}
    public boolean getPower(){return power;}
    public Point getPoint(){
        return new Point(image.getPos().getPosX(), image.getPos().getPosY());
    }
    public int getInitMoveSpeed(){return initMoveSpeed;}
    public double getMoveSpeed(){return moveSpeed;}
    public void setMoveSpeed(double moveSpeed){this.moveSpeed = moveSpeed;}
    public int getInvincibleTime(){return invincibleTime;}
    public int getShootCd(){return shootCd;}
    public void setShootCd(int shootCd){
        this.shootCd = shootCd;
    }
    public Drawing getDrawing(){return image;}
    public bagel.Image getImage(){return image.getImage();}
    public void moveLeft(){
        if(!(image.getPos().getPosX() - 28.0 <= 0.0)){
            image.getPos().setPosXLeft(moveSpeed);
        }
    }
    public void moveRight(int windowWidth){
        if(!(image.getPos().getPosX() + 28.0 >= windowWidth)){
            image.getPos().setPosXRight(moveSpeed);
        }
    }
    public void setCountDown(int countDownFrame){
        this.countDownFrame = countDownFrame;
    }
    //If timeScale > 0: frame = frame + frameBuffer2
    public boolean shootAllow(int frame){
        return frame >= countDownFrame + shootCd;
    }
    public boolean enemyCollision(ShootingEnemy.EnemyProjectile enemyPro){
        return image.getImage().getBoundingBoxAt(getPoint()).
                intersects(enemyPro.getImage().getBoundingBoxAt(enemyPro.getPoint()));
    }
    public boolean enemyCollision(EnemyShip enemy){
        return image.getImage().getBoundingBoxAt(getPoint()).
                intersects(enemy.getImage().getBoundingBoxAt(enemy.getPoint()));
    }
    public boolean powCollision(Powerups pow){
        if(image.getImage().getBoundingBoxAt(getPoint()).
                intersects(pow.getImage().getBoundingBoxAt(pow.getPoint()))){
            power = true;
            return true;
        }
        return false;
    }
}
