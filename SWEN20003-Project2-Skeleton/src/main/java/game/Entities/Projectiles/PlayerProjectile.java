package game.Entities.Projectiles;

import bagel.Image;
import game.Entities.Enemies.EnemyShip;
import game.Entities.Enemies.ShootingEnemy;
import game.GameModes.SpeedUpDown;
import game.Info.Drawing;
import game.Info.Position;

import java.util.Properties;

public class PlayerProjectile extends Projectile {

    public PlayerProjectile(Properties gameProps, double posX, double posY, SpeedUpDown speed) {
        super(new Drawing(new Image(gameProps.getProperty("projectile.image")), posX, posY),
                Integer.parseInt(gameProps.getProperty("projectile.movementSpeed")), speed);
    }
    public boolean enemyProCollision(ShootingEnemy.EnemyProjectile enemyPro){
        return getImage().getBoundingBoxAt(getPoint()).intersects(
                enemyPro.getImage().getBoundingBoxAt(enemyPro.getPoint()));
    }
    public boolean enemyCollision(EnemyShip enemy){
        return getImage().getBoundingBoxAt(getPoint()).intersects(
                enemy.getImage().getBoundingBoxAt(enemy.getPoint()));
    }
    public void outOfBound(){
        if(getDrawing().getPos().getPosY() + 21.0 <= 0.0){
            setDead();
        }
    }
    public void appear(){
        getDrawing().draw(getImage(), getDrawing().getPos(), false);
    }
}
