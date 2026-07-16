package game.Screens.EndScreens;

import bagel.Font;
import bagel.Input;
import game.Info.Drawing;

import java.util.Properties;

public class WinState extends EndScreen{
    private Drawing winDraw;
    private Font winFont;
    public WinState(Properties gameProps) {
        super(gameProps);
        winFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("end.win.size")));
        winDraw = new Drawing(gameProps.getProperty("end.win.text"), winFont,
                        Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                                winFont.getWidth(gameProps.getProperty("end.win.text"))/2,
                            Double.parseDouble(gameProps.getProperty("end.win.posY")), gameProps);
    }

    @Override
    public void update(Properties gameProps, Input input) {
        for(Drawing instruct: getInstructionDraw()){
            instruct.draw(instruct.getText(), instruct.getTextFont(), instruct.getPos());
        }
        winDraw.draw(winDraw.getText(), winFont, winDraw.getPos());
    }
}
