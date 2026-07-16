package game.Screens;

public class FrameBuffer {
    private double frameBuffer1 = 0;

    public FrameBuffer(){
    }

    public double getFrameBuffer1() {
        return frameBuffer1;
    }

    public void buffer(int timeScale) {
        frameBuffer1 += 1.0/(double)(-timeScale);
    }
    //Do release before buffer, as frames are counted after each update() calls
    public boolean release(){
        if(frameBuffer1 % 1.0 == 0.0){
            frameBuffer1 = 0;
            return true;
        }
        return false;
    }
}
