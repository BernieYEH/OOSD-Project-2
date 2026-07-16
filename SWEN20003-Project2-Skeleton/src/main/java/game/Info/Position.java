package game.Info;

public class Position {
    private double posX;
    private double posY;

    public Position(double posX, double posY){
        this.posX = posX;
        this.posY = posY;
    }

    public double getPosX() {
        return posX;
    }
    public double getPosY() {
        return posY;
    }

    public void setPosXLeft(double moveSpeed){
        posX -= moveSpeed;
    }
    public void setPosXRight(double moveSpeed){
        posX += moveSpeed;
    }
    public void setPosYDown(double moveSpeed){
        posY += moveSpeed;
    }
    public void setPosYUp(double moveSpeed){
        posY -= moveSpeed;
    }
}
