package game.GameModes;

import game.Entities.Enemies.EnemyShip;
import game.Entities.Explosions.Explosion;
import game.Entities.Powers.Powerups;
import game.Entities.Projectiles.PlayerProjectile;
import game.Entities.Projectiles.Projectile;
import game.Info.Wave;

import java.util.ArrayList;

public class NextWave extends DevModeControl{
    public NextWave(){}
    public void destroy(ArrayList<EnemyShip> enemies, ArrayList<PlayerProjectile> pros,
                        ArrayList<Powerups> powerups,
                        ArrayList<Explosion> exs, Wave wave){
        for(EnemyShip enemy: enemies){
            if(enemy.getAppearWave() == wave.getCurrentWave()){
                enemy.setDead();
            }
        }
        for(Powerups pow: powerups){
            if(pow.getAppearWave() == wave.getCurrentWave()){
                pow.deactivate();
                pow.setDead();
            }
        }
        pros.clear();
        exs.clear();
    }
}
