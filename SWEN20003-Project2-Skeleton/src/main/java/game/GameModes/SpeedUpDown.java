package game.GameModes;

import bagel.Input;
import bagel.Keys;
import game.Entities.Enemies.EnemyShip;
import game.Entities.Enemies.ShootingEnemy;
import game.Entities.PlayerShip;
import game.Entities.Powers.Powerups;
import game.Entities.Projectiles.PlayerProjectile;

import java.util.ArrayList;

public class SpeedUpDown extends DevModeControl{
    private int timeScale;
    private int speedFactor = 1;
    public SpeedUpDown(int timeScale){
        //This timeScale is always 1 with initialisation
        this.timeScale = timeScale;
    }
    //Remember to put in the same timeScale for each wave
    public int getTimeScale() {
        return timeScale;
    }
    public void speedUp(){
        activate = true;
        if(timeScale == -2){
            timeScale = 1;
        }
        else{
            timeScale++;
        }
        if(timeScale == 1){
            activate = false;
        }
    }
    public void speedDown(){
        activate = true;
        if(timeScale == 1){
            timeScale = -2;
        }
        else{
            timeScale--;
        }
        if(timeScale == 1){
            activate = false;
        }
    }
    public void continueWave(PlayerShip player, ArrayList<EnemyShip> enemies,
                             ArrayList<PlayerProjectile> pros, ArrayList<Powerups> pows){
        if(timeScale < 0){
            player.setMoveSpeed(player.getInitMoveSpeed()*(speedFactor*(1.0/(double)(-timeScale))));
            for(EnemyShip enemy: enemies){
                enemy.setMoveSpeed(enemy.getInitMoveSpeed()*(speedFactor*(1.0/(double)(-timeScale))));
                if(enemy instanceof ShootingEnemy){
                    for(ShootingEnemy.EnemyProjectile enemyPro: ((ShootingEnemy)enemy).getEnemyPro()){
                        enemyPro.setMoveSpeed(enemyPro.getInitMoveSpeed()*(speedFactor*(1.0/(double)(-timeScale))));
                    }
                }
            }
            for(PlayerProjectile pro: pros){
                pro.setMoveSpeed(pro.getInitMoveSpeed()*(speedFactor*(1.0/(double)(-timeScale))));
            }
            for(Powerups pow: pows){
                pow.setMoveSpeed(pow.getInitMoveSpeed()*(speedFactor*(1.0/(double)(-timeScale))));
            }
        }
        else{
            player.setMoveSpeed(player.getInitMoveSpeed()*speedFactor*timeScale);
            for(EnemyShip enemy: enemies){
                enemy.setMoveSpeed(enemy.getInitMoveSpeed()*speedFactor*timeScale);
                if(enemy instanceof ShootingEnemy){
                    for(ShootingEnemy.EnemyProjectile enemyPro: ((ShootingEnemy)enemy).getEnemyPro()){
                        enemyPro.setMoveSpeed(enemyPro.getInitMoveSpeed()*speedFactor*timeScale);
                    }
                }
            }
            for(PlayerProjectile pro: pros){
                pro.setMoveSpeed(pro.getInitMoveSpeed()*speedFactor*timeScale);
            }
            for(Powerups pow: pows){
                pow.setMoveSpeed(pow.getInitMoveSpeed()*speedFactor*timeScale);
            }
        }
    }
    public void speedUpDown(Input input, PlayerShip player, ArrayList<EnemyShip> enemies,
                            ArrayList<PlayerProjectile> pros, ArrayList<Powerups> pows){
        if(input.wasPressed(Keys.G)){
            speedUp();
        }
        else if(input.wasPressed(Keys.F)){
            speedDown();
        }
        continueWave(player, enemies, pros, pows);
    }
}
