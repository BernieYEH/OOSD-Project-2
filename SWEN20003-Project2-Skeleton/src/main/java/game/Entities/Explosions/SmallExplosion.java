package game.Entities.Explosions;

import bagel.Image;
import game.Info.Drawing;

import java.util.Properties;

public class SmallExplosion extends Explosion {
    public SmallExplosion(Properties gameProps, double posX, double posY, int appearFrame) {
        super(new Drawing(new Image(gameProps.getProperty("explosion.small.image")), posX, posY), appearFrame,
                Integer.parseInt(gameProps.getProperty("explosion.small.duration")));
    }
}
