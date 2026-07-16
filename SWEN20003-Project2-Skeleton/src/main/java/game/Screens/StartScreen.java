package game.Screens;

import bagel.Font;
import bagel.Input;
import game.Entities.PlayerShip;
import game.Info.Drawing;

import java.util.ArrayList;
import java.util.Properties;

public class StartScreen implements Screens{

    private Font startTextFont;
    private Drawing startDraw;

    private String[] instructions;
    private Font intructionFont;
    private ArrayList<Drawing> instructionDraw = new ArrayList<>();
    private int windowWidth;

    public StartScreen(Properties gameProps, PlayerShip player){
        windowWidth = Integer.parseInt(gameProps.getProperty("window.width"));
        startTextFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("start.title.size")));
        startDraw = new Drawing(gameProps.getProperty("start.title.text"), startTextFont,
                Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                        startTextFont.getWidth(gameProps.getProperty("start.title.text"))/2,
                Double.parseDouble(gameProps.getProperty("start.title.posY")), gameProps);
        instructions = gameProps.getProperty("start.instructionsList.text").split(",");
        intructionFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("text.size")));
        for(int i=0; i < instructions.length; i++){
            instructionDraw.add(new Drawing(instructions[i], intructionFont,
                    Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                            intructionFont.getWidth(instructions[i])/2,
                    Double.parseDouble(gameProps.getProperty("start.instructionsList.startPosY")) +
                            i*Double.parseDouble(gameProps.getProperty("start.instructionsList.rowGap")), gameProps));
        }
    }
    @Override
    public void update(Properties gameProps, Input input) {
        startDraw.draw(startDraw.getText(), startTextFont, startDraw.getPos());
        for(Drawing instruct: instructionDraw){
            instruct.draw(instruct.getText(), intructionFont, instruct.getPos());
        }
    }
}
