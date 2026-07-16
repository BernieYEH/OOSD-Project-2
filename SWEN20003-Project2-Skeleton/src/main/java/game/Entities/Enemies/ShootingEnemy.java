package game.Entities.Enemies;

import bagel.Image;
import game.Entities.Projectiles.Projectile;
import game.GameModes.SpeedUpDown;
import game.Info.Drawing;
import game.Info.Position;

import java.util.ArrayList;
import java.util.Properties;

public class ShootingEnemy extends EnemyShip {
    private int firingRate;
    private int initShootTime;
    private int shootTime;
    private bagel.Image enemyProImage;
    private int initProMoveSpeed;
    private int enemyProScore;
    private int windowWidth;
    private ArrayList<ShootingEnemy.EnemyProjectile> enemyPro = new ArrayList<>();
    public ShootingEnemy(Properties gameProps, int numberOfWaves, int numberOfEntities) {
        super(new Drawing(new Image(gameProps.getProperty("enemy.shooting.image")),
                Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".enemy."+numberOfEntities+".posX")),
                -28.0, Math.PI/2),
                Integer.parseInt(gameProps.getProperty("score.destroyedEnemy.shooting")),
                gameProps, numberOfWaves, numberOfEntities);
        this.firingRate =  Integer.parseInt(gameProps.getProperty("enemy.shooting.firingRate"));
        initShootTime = firingRate + getInitArrivalTime();
        this.shootTime = firingRate + getInitArrivalTime();
        this.enemyProImage = new Image(gameProps.getProperty("enemyProjectile.image"));
        this.initProMoveSpeed = Integer.parseInt(gameProps.getProperty("enemyProjectile.movementSpeed"));
        this.enemyProScore = Integer.parseInt(gameProps.getProperty("score.hitProjectile"));
        this.windowWidth = Integer.parseInt(gameProps.getProperty("window.width"));
    }

    //Composition relationship
    public class EnemyProjectile extends Projectile {
        private int enemyProScore;
        public EnemyProjectile(Drawing enemyPro, int initMoveSpeed,
                               int enemyProScore, SpeedUpDown speed) {
            super(enemyPro, initMoveSpeed, speed);
            this.enemyProScore = enemyProScore;
        }
        public void outOfBound(int windowHeight){
            if(getDrawing().getPos().getPosY() - 15.0 >= windowHeight){
                setDead();
            }
        }
        public int getEnemyProScore(){
            return enemyProScore;
        }
    }
    public void updateShootTime(int currentFrame){
        shootTime = initShootTime - currentFrame;
    }
    public ArrayList<EnemyProjectile> getEnemyPro(){return enemyPro;}

    public void shoot(int frame, SpeedUpDown speed) {
        if (shootTime <= 0) {
            enemyPro.add(new EnemyProjectile(new Drawing(enemyProImage, super.getPosition().getPosX(), super.getPosition().getPosY()),
                    initProMoveSpeed, enemyProScore, speed));
            initShootTime += firingRate;
            updateShootTime(frame);
        } else {
            updateShootTime(frame);
        }
        if (!enemyPro.isEmpty()) {
            for (EnemyProjectile pros : enemyPro) {
                pros.getDrawing().draw(pros.getImage(), pros.getDrawing().getPos(), false);
            }
        }
    }
}
