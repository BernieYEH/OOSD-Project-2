package game.Info;

import bagel.Font;
import game.Entities.Enemies.EnemyShip;
import game.Entities.Powers.Powerups;
import game.Entities.Enemies.ShootingEnemy;
import game.GameModes.NextWave;

import java.util.ArrayList;
import java.util.Properties;

public class Wave {
    private Drawing waveDraw;
    private int totalWaves;
    private int currentWave;
    private int waveClearScore;
    private String[] wavePosition;
    private boolean waveEnemyComplete = true;
    private boolean wavePowerupComplete = true;
    private boolean gameFinished = false;

    public Wave(Properties gameProps, Font textFont, int totalWaves){
        wavePosition = gameProps.getProperty("wave.pos").split(",");
        this.waveDraw = new Drawing(gameProps.getProperty("wave.text") + " " + 1, textFont,
                Double.parseDouble(wavePosition[0]), Double.parseDouble(wavePosition[1]), gameProps);
        this.totalWaves = totalWaves;
        this.currentWave = 1;
        this.waveClearScore = Integer.parseInt(gameProps.getProperty("score.waveCompleted"));
    }
    public void writeWaveText(Properties gameProps){
        waveDraw.setText(gameProps.getProperty("wave.text") + " " + currentWave);
    }
    public Drawing getDrawing(){return waveDraw;}
    public int getWaveClearScore(){
        return waveClearScore;
    }
    public int getCurrentWave(){
        return currentWave;
    }
    public boolean checkWaveFinished(){
        return currentWave == totalWaves;
    }

    public int getTotalWaves() {return totalWaves;}
    public boolean getGameFinished(){return gameFinished;}
    public void setGameFinished() {gameFinished = true;}
    public void waveIncrement(){
        currentWave++;
    }

    public boolean checkWaveComplete(ArrayList<EnemyShip> enemy,
                                     ArrayList<Powerups> pow){
        for(EnemyShip each: enemy){
            if(each.getAppearWave() == currentWave){
                waveEnemyComplete = false;
                break;
            }
            else{
                waveEnemyComplete = true;
            }
        }
        for(Powerups powerups: pow){
            if(powerups.getAppearWave() == currentWave){
                wavePowerupComplete = false;
                break;
            }
            else{
                wavePowerupComplete = true;
            }
        }
        if(enemy.isEmpty() && pow.isEmpty()){
            return true;
        }
        return waveEnemyComplete && wavePowerupComplete;
    }
}
