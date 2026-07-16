package game.Info;

import bagel.DrawOptions;
import bagel.Font;

import java.util.Properties;

public class Drawing {
    private bagel.Image image;
    private Position pos;
    private String text;
    private Font textFont;
    private String texts;
    private double textGap;
    private DrawOptions rotation = new DrawOptions();
    private DrawOptions textColour = new DrawOptions();
    private String[] textColourValues;

    public Drawing(bagel.Image image, double posX, double posY){
        this.image = image;
        pos = new Position(posX, posY);
    }
    public Drawing(bagel.Image image, double posX, double posY, double rotation){
        this.image = image;
        pos = new Position(posX, posY);
        this.rotation.setRotation(rotation);
    }
    public Drawing(String text, Font textFont, double posX, double posY, Properties gameProps){
        this.text = text;
        this.textFont = textFont;
        pos = new Position(posX, posY);
        textColourValues = gameProps.getProperty("text.colour").split(",");
    }

    public bagel.Image getImage(){
        return image;
    }
    public Position getPos() {
        return pos;
    }
    public void draw(bagel.Image image, Position pos, boolean rotate){
        if(rotate){
            image.draw(pos.getPosX(), pos.getPosY(), rotation);
        }
        else{
            image.draw(pos.getPosX(), pos.getPosY());
        }
    }
    public void setText(String text){this.text = text;}
    public String getText() {return text;}
    public Font getTextFont() {return textFont;}
    public void draw(String text, Font textFont, Position pos){
        textFont.drawString(text, pos.getPosX(), pos.getPosY(),
                            textColour.setBlendColour(Double.parseDouble(textColourValues[0]),
                                                    Double.parseDouble(textColourValues[1]),
                                                    Double.parseDouble(textColourValues[2])));
    }
}
