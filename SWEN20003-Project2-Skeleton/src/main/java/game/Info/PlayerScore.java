package game.Info;

import bagel.Font;
import game.Entities.Enemies.EnemyShip;
import game.Entities.PlayerShip;
import game.Entities.Powers.Powerups;
import game.Entities.Enemies.ShootingEnemy;

import java.util.Properties;

public class PlayerScore {
    private Drawing scoreDraw;
    private int score = 0;
    private String[] scorePosition;

    public PlayerScore(Properties gameProps, Font textFont){
        scorePosition = gameProps.getProperty("score.pos").split(",");
        this.scoreDraw = new Drawing(gameProps.getProperty("score.text") + " " + score,
                                    textFont,
                                    Double.parseDouble(scorePosition[0]),
                                    Double.parseDouble(scorePosition[1]), gameProps);
    }
    public void writeScoreText(Properties gameProps){
        scoreDraw.setText(gameProps.getProperty("score.text") + " " + score);
    }
    public Drawing getDrawing() {
        return scoreDraw;
    }
    public void decrement(PlayerShip player){
        if(score - player.getGotHitScore() <= 0){
            score = 0;
        }
        else{
            score -= player.getGotHitScore();
        }
    }

    public void increment(Powerups pow){
        score += pow.getPowScore();
    }

    public void increment(ShootingEnemy.EnemyProjectile enemyPro){
        score += enemyPro.getEnemyProScore();
    }

    public void increment(EnemyShip enemy){
        score += enemy.getEnemyShipScore();
    }

    public void increment(Wave wave){
        score += wave.getWaveClearScore();
    }
}
