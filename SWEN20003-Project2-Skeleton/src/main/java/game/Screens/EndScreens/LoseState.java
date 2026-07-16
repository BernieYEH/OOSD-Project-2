package game.Screens.EndScreens;

import bagel.Font;
import bagel.Input;
import bagel.Keys;
import game.Entities.PlayerShip;
import game.Info.Drawing;

import java.util.Properties;

public class LoseState extends EndScreen{
    /*
    end.lose.text = a string
    gameData.properties: end.lose.size = an integer
    gameData.properties: end.lose.posY = a double value*/
    private Drawing loseDraw;
    private Font loseFont;

    public LoseState(Properties gameProps) {
        super(gameProps);
        loseFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("end.lose.size")));
        loseDraw = new Drawing(gameProps.getProperty("end.lose.text"), loseFont,
                        Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                                    loseFont.getWidth(gameProps.getProperty("end.lose.text"))/2,
                            Double.parseDouble(gameProps.getProperty("end.lose.posY")), gameProps);
    }
    @Override
    public void update(Properties gameProps, Input input) {
        for(Drawing instruct: getInstructionDraw()){
            instruct.draw(instruct.getText(), instruct.getTextFont(), instruct.getPos());
        }
        loseDraw.draw(loseDraw.getText(), loseFont, loseDraw.getPos());
    }
}
