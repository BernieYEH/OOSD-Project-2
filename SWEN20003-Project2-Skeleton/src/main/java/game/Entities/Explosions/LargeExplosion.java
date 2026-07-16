package game.Entities.Explosions;

import bagel.Image;
import game.Info.Drawing;

import java.util.Properties;

public class LargeExplosion extends Explosion {
    public LargeExplosion(Properties gameProps, double posX, double posY, int appearFrame) {
        super(new Drawing(new Image(gameProps.getProperty("explosion.large.image")), posX, posY), appearFrame,
                Integer.parseInt(gameProps.getProperty("explosion.large.duration")));
    }
}
