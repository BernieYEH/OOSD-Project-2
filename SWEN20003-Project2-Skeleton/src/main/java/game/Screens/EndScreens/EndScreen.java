package game.Screens.EndScreens;

import bagel.Font;
import bagel.Input;
import game.Entities.PlayerShip;
import game.Screens.Screens;
import game.Info.Drawing;

import java.util.ArrayList;
import java.util.Properties;

public class EndScreen implements Screens {
    private String[] instructions;
    private ArrayList<Drawing> instructionDraw = new ArrayList<>();
    private Font endTextFont;

    /*
        If the player presses the space key, the game immediately restarts
        at a new Battle screen state (as if a new game had begun – 0 score, full lives, etc.)
    */
    public EndScreen(Properties gameProps){
        instructions = gameProps.getProperty("end.instructionsList.text").split(",");
        endTextFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("text.size")));
        for(int i=0; i < instructions.length; i++){
            instructionDraw.add(new Drawing(instructions[i], endTextFont,
                    Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                            endTextFont.getWidth(instructions[i])/2,
                    Double.parseDouble(gameProps.getProperty("end.instructionsList.startPosY")) +
                            i*Double.parseDouble(gameProps.getProperty("end.instructionsList.rowGap")), gameProps));
        }
    }
    public ArrayList<Drawing> getInstructionDraw(){return instructionDraw;}

    @Override
    public void update(Properties gameProps, Input input) {
    }
}
