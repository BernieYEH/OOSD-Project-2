package game.Entities.Explosions;

import game.Info.Drawing;

public class Explosion {
    private Drawing image;
    private int appearFrame;
    private int appearDuration;
    private boolean alive;

    public Explosion(Drawing image, int appearFrame, int appearDuration){
        this.image = image;
        this.appearFrame = appearFrame;
        this.appearDuration = appearDuration;
        alive = true;
    }

    public Drawing getDrawing() {
        return image;
    }
    public bagel.Image getImage() {
        return image.getImage();
    }
    public void setDead(){
        alive = false;
    }
    public boolean getAlive(){return alive;}
    public int getAppearFrame(){
        return appearFrame;
    }
    public void setAppearFrame(int appearFrame) {
        this.appearFrame = appearFrame;
    }
    public int getAppearDuration() {
        return appearDuration;
    }
    public void setAppearDuration(int appearDuration) {
        this.appearDuration = appearDuration;
    }

    public boolean appearance(int frame){
        return frame > appearFrame + appearDuration;
    }
}
