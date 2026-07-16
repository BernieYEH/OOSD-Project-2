package game.Entities.Enemies;

import bagel.Image;
import game.Info.Drawing;
import game.Info.Position;

import java.util.Properties;

public class StrafingEnemy extends EnemyShip {
    private boolean left = false;
    private int windowWidth;
    public StrafingEnemy(Properties gameProps, int numberOfWaves, int numberOfEntities) {
        super(new Drawing(new Image(gameProps.getProperty("enemy.strafing.image")),
                Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".enemy."+numberOfEntities+".posX")),
                -28.0, Math.PI/2),
                Integer.parseInt(gameProps.getProperty("score.destroyedEnemy.strafing")),
                gameProps, numberOfWaves, numberOfEntities);
        this.windowWidth = Integer.parseInt(gameProps.getProperty("window.width"));
        if(getDrawing().getPos().getPosX() < ((double)windowWidth)/2.0){
            left = true;
        }

    }
    public void setPosX(){
        if(getDrawing().getPos().getPosX() - 111.0/2.0 <= 0.0){
            left = false;
        }
        else if(getDrawing().getPos().getPosX() + 111.0/2.0 >= (double)windowWidth){
            left = true;
        }
        if(left){
            getDrawing().getPos().setPosXLeft(getMoveSpeed());
        }
        else{
            getDrawing().getPos().setPosXRight(getMoveSpeed());
        }
    }
}
