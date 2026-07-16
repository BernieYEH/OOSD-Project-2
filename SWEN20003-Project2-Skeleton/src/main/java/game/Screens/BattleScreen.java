package game.Screens;

import bagel.Font;
import bagel.Image;
import bagel.Input;
import bagel.Keys;
import game.Entities.Enemies.*;
import game.Entities.Explosions.Explosion;
import game.Entities.Explosions.LargeExplosion;
import game.Entities.Explosions.SmallExplosion;
import game.Entities.PlayerShip;
import game.Entities.Powers.*;
import game.Entities.Projectiles.PlayerProjectile;
import game.GameModes.*;
import game.Info.*;

import java.util.ArrayList;
import java.util.Properties;

public class BattleScreen implements Screens{
    private Font textFont;
    private int windowWidth;
    private int windowHeight;
    private PlayerShip player;

    private int numberOfWaves = 0;
    private int numberOfEntities = 0;

    private ArrayList<EnemyShip> enemies = new ArrayList<>();
    private String enemyType;
    private String enemyArrivalTime;
    private boolean isEnemy = true;
    private String enemyString;

    private PlayerLives lives;

    private ArrayList<PlayerProjectile> pros = new ArrayList<>();

    private ArrayList<Powerups> powerups = new ArrayList<>();
    private boolean isPowerups = true;
    private String powArrivalTime;
    private String powType;
    private int previousPowerUp;
    private Shield waveShield;
    private boolean firstPowerup = true;

    private ArrayList<Explosion> exs = new ArrayList<>();

    private PlayerScore score;

    private Wave wave;

    //Dev-Mode controls
    private SpeedUpDown speed;
    private Invincible invincible;
    private Restart restart;
    private NextWave nextWave;

    //Pause screen
    private PauseScreen pauseScreen;
    private boolean pause = false;

    private int timeScale = 1;
    private int frame = 0;
    private FrameBuffer frameBuffer;

    public class PauseScreen implements Screens {
        private Font pauseTitleFont;
        private Drawing pauseTitleDraw;
        private Font pauseFont;
        private String[] controlList;
        private ArrayList<Drawing> controls = new ArrayList<>();
        private Drawing timeScaleDraw;
        private String[] timeScalePosition;
        public PauseScreen(Properties gameProps){
            pauseTitleFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("pausedTitle.size")));
            pauseFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("text.size")));
            pauseTitleDraw = new Drawing(gameProps.getProperty("pausedTitle.text"), pauseTitleFont,
                    Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                            pauseTitleFont.getWidth(gameProps.getProperty("pausedTitle.text"))/2,
                    Double.parseDouble(gameProps.getProperty("pausedTitle.posY")), gameProps);
            controlList = gameProps.getProperty("controlsList.text").split(",");
            for(int i=0; i < controlList.length; i++){
                controls.add(new Drawing(controlList[i], pauseFont,
                        Double.parseDouble(gameProps.getProperty("window.width"))/2 -
                                pauseFont.getWidth(controlList[i])/2,
                        Double.parseDouble(gameProps.getProperty("controlsList.startPosY")) +
                                i*Double.parseDouble(gameProps.getProperty("controlsList.rowGap")), gameProps));
            }
            timeScalePosition = gameProps.getProperty("timescale.pos").split(",");
            timeScaleDraw = new Drawing(gameProps.getProperty("timescale.text") + " " + timeScale, pauseFont,
                                        Double.parseDouble(timeScalePosition[0]),
                                        Double.parseDouble(timeScalePosition[1]), gameProps);
        }

        @Override
        public void update(Properties gameProps, Input input) {
            if(timeScale > 0){
                timeScaleDraw.setText(gameProps.getProperty("timescale.text") + " " + timeScale);
            }
            else{
                timeScaleDraw.setText(gameProps.getProperty("timescale.text") + "1/" + (-timeScale));
            }
            pauseTitleDraw.draw(pauseTitleDraw.getText(), pauseTitleFont, pauseTitleDraw.getPos());
            for(Drawing control: controls){
                control.draw(control.getText(), pauseFont, control.getPos());
            }
            timeScaleDraw.draw(timeScaleDraw.getText(), pauseFont, timeScaleDraw.getPos());
        }
    }

    //Use .getClass() to check different types of entities with the same superclass
    public BattleScreen(Properties gameProps, PlayerShip player){
        windowWidth = Integer.parseInt(gameProps.getProperty("window.width"));
        windowHeight = Integer.parseInt(gameProps.getProperty("window.height"));
        textFont = new Font(gameProps.getProperty("text.font"), Integer.parseInt(gameProps.getProperty("text.size")));
        //Pause screen
        pauseScreen = new PauseScreen(gameProps);
        //Playership
        this.player = player;
        //All enemies
        for(String key : gameProps.stringPropertyNames()){
            if(key.contains(".enemy.0.arrivalTime")){
                numberOfWaves++;
            }
        }
        for(int i=1; i <= numberOfWaves; i++){
            while(gameProps.containsKey("wave."+i+".enemy."+numberOfEntities+".arrivalTime")){
                enemyArrivalTime = gameProps.getProperty("wave."+i+".enemy."+numberOfEntities+".arrivalTime");
                enemyType = gameProps.getProperty("wave." + i + ".enemy." + numberOfEntities + ".type");
                if(enemyType.equals("regular")){
                    enemies.add(new EnemyShip(new Drawing(new Image(gameProps.getProperty("enemy.regular.image")),
                            Double.parseDouble(gameProps.getProperty("wave."+numberOfWaves+".enemy."+numberOfEntities+".posX")),
                            -28.0, Math.PI/2),
                            Integer.parseInt(gameProps.getProperty("score.destroyedEnemy.regular")),
                            gameProps, i, numberOfEntities));
                }
                else if(enemyType.equals("strafing")){
                    enemies.add(new StrafingEnemy(gameProps, i, numberOfEntities));
                }
                else if(enemyType.equals("shooting")){
                    enemies.add(new ShootingEnemy(gameProps, i, numberOfEntities));
                }
                numberOfEntities++;
            }
            numberOfEntities = 0;
        }
        numberOfEntities = 0;
        //Player's lives
        //Remember to put the gaps between each image in update()
        lives = new PlayerLives(gameProps);
        //All powerups
        for(int i=1; i <= numberOfWaves; i++){
            while(gameProps.containsKey("wave."+i+".powerup."+numberOfEntities+".arrivalTime")){
                powArrivalTime = gameProps.getProperty("wave."+i+".powerup."+numberOfEntities+".arrivalTime");
                powType = gameProps.getProperty("wave."+i+".powerup."+numberOfEntities+".type");
                if(powType.equals("shield")){
                    powerups.add(new Shield(gameProps, i, numberOfEntities));
                }
                else if(powType.equals("cooldown")){
                    powerups.add(new Cooldown(gameProps, i, numberOfEntities));
                }
                else if(powType.equals("engine")){
                    powerups.add(new Engine(gameProps, i, numberOfEntities));
                }
                else if(powType.equals("life")){
                    powerups.add(new Life(gameProps, i, numberOfEntities));
                }
                numberOfEntities++;
            }
            numberOfEntities = 0;
        }
        //Player scores
        score = new PlayerScore(gameProps, textFont);
        //Waves
        wave = new Wave(gameProps, textFont, numberOfWaves+1);
        //Dev-Mode controls
        speed = new SpeedUpDown(timeScale);
        invincible = new Invincible(new Image(gameProps.getProperty("invincibility.image")));
        restart = new Restart();
        nextWave = new NextWave();
        //Frame buffer
        this.frameBuffer = new FrameBuffer();
    }

    //Use this to switch to lose state
    public PlayerLives getLives(){return lives;}

    //Use this to switch to win state
    public Wave getWave(){return wave;}

    //Use this to stop moving player ship
    public boolean getPause(){return pause;}

    @Override
    public void update(Properties gameProps, Input input) {
        //Switch to pause screen
        if(input.wasPressed(Keys.ESCAPE)){
            pause = !pause;
        }
        //Dev-mode controls
        //Speed up/Speed down
        speed.speedUpDown(input, player, enemies, pros, powerups);
        timeScale = speed.getTimeScale();
        //Invincible
        if(input.wasPressed(Keys.I)){
            if(!invincible.getActivate()){
                invincible.setInvincible();
                invincible.activation();
            }
            else{
                invincible.turnOffInvincible();
                invincible.turnOff();
            }
        }
        //Next wave
        if(input.wasPressed(Keys.N)){
            nextWave.destroy(enemies, pros, powerups, exs, wave);
            nextWave.activation();
            wave.waveIncrement();
            if(wave.getCurrentWave() == wave.getTotalWaves()){
                wave.setGameFinished();
            }
            score.increment(wave);
            frame = 0;
        }
        //Powerups
        for(Powerups pow: powerups){
            if(!pow.getAlive() && !pow.getActivate()){
                pow.appearance(frame, wave);
            }
            if(pow.getAlive() && !pow.getActivate()){
                pow.getDrawing().draw(pow.getImage(), pow.getDrawing().getPos(), false);
                //Check player & powerups collision
                if(player.powCollision(pow)){
                    score.increment(pow);
                    pow.setDead();
                    if(firstPowerup){
                        previousPowerUp = powerups.indexOf(pow);
                        firstPowerup = false;
                    }
                    else{
                        if(powerups.get(previousPowerUp) instanceof Shield){
                            ((Shield)powerups.get(previousPowerUp)).turnOff(invincible);
                        }
                        powerups.get(previousPowerUp).setDead();
                        previousPowerUp = powerups.indexOf(pow);
                    }
                    if(pow instanceof Engine){
                        ((Engine)pow).increaseMoveSpeed(player);
                        pow.setActivateFrame(frame);
                        pow.activate();
                    }
                    else if(pow instanceof Cooldown){
                        ((Cooldown)pow).reduce(player);
                        pow.setActivateFrame(frame);
                        pow.activate();
                    }
                    else if(pow instanceof Shield){
                        ((Shield)pow).setInvincible(invincible);
                        pow.setActivateFrame(frame);
                        pow.activate();
                    }
                    else if(pow instanceof Life){
                        ((Life)pow).incrementLife(lives);
                    }
                }
                if(!pause){
                    pow.moveDown();
                }
                pow.offScreen(windowHeight);
            }
            if(pow.getActivate()){
                if(pow instanceof Shield){
                    ((Shield)pow).checkDuration(frame, invincible, true);
                }
                else{
                    pow.checkDuration(frame, player);
                }
            }
        }
        //Remove any dead powerups
        for (int i = powerups.size() - 1; i >= 0; i--) {
            if (powerups.get(i).getAppearWave() == wave.getCurrentWave() &&
                    powerups.get(i).getHasAlived() &&
                    (!powerups.get(i).getAlive() && !powerups.get(i).getActivate())) {
                if(i == previousPowerUp){
                    firstPowerup = true;
                }
                powerups.remove(i);
            }
        }
        //Explosions
        for(Explosion ex: exs){
            if(exs.isEmpty()){
                break;
            }
            if(ex.appearance(frame)){
                ex.setDead();
            }
            else{
                ex.getDrawing().draw(ex.getImage(), ex.getDrawing().getPos(), false);
            }
        }
        //Remove any dead explosions
        for (int i = exs.size() - 1; i >= 0; i--) {
            if (!exs.get(i).getAlive()) {
                exs.remove(i);
            }
        }

        //Ships
        //Player
        if(player.getInvincibleTime() <= frame && waveShield == null){
            waveShield = new Shield(gameProps);
            waveShield.activate();
            waveShield.setActivateFrame(frame);
            invincible.setTempShieldEffect();
        }
        if(waveShield != null){
            waveShield.checkDuration(frame, invincible, false);
            if(!waveShield.getAlive() && !waveShield.getActivate() && waveShield.getHasAlived()){
                waveShield = null;
            }
        }
        if(invincible.getShieldEffect() || invincible.getInvincible() || invincible.getTempShieldEffect()){
            invincible.getImage().draw(player.getPoint().x, player.getPoint().y);
        }
        //Enemy
        for(EnemyShip enemy: enemies){
            if(!enemy.getAlive()){
                enemy.appear(frame, wave);
            }
            if(enemy.getAlive()){
                enemy.getDrawing().draw(enemy.getImage(), enemy.getDrawing().getPos(), true);
                if(enemy instanceof StrafingEnemy && !pause){
                    ((StrafingEnemy)enemy).setPosX();
                }
                if(!pause){
                    enemy.moveDown();
                }
                //Check enemy & player collision
                if(player.enemyCollision(enemy)){
                    if(!invincible.getShieldEffect() && !invincible.getInvincible() && !invincible.getTempShieldEffect()){
                        lives.decrement();
                        score.decrement(player);
                    }
                    enemy.setDead();
                    exs.add(new LargeExplosion(gameProps, enemy.getPosition().getPosX(), enemy.getPosition().getPosY(), frame));
                }
                //Check player projectile & enemy ship collision
                if(!pros.isEmpty()){
                    for(PlayerProjectile playerPro: pros){
                        if(playerPro.enemyCollision(enemy)){
                            score.increment(enemy);
                            playerPro.setDead();
                            enemy.setDead();
                            exs.add(new LargeExplosion(gameProps, enemy.getPosition().getPosX(), enemy.getPosition().getPosY(), frame));
                        }
                    }
                }
                //Check if enemy is offscreen
                enemy.offScreen(windowHeight);
            }
            //Firing rate for each shooting enemy might be 0
            if(enemy instanceof ShootingEnemy && enemy.getAlive() && !pause){
                ((ShootingEnemy)enemy).shoot(frame, speed);
                for(ShootingEnemy.EnemyProjectile enemyPro: ((ShootingEnemy) enemy).getEnemyPro()){
                    //Check enemy projectile & player collision
                    if(player.enemyCollision(enemyPro)){
                        if(!invincible.getShieldEffect() && !invincible.getInvincible() && !invincible.getTempShieldEffect()){
                            lives.decrement();
                            score.decrement(player);
                        }
                        enemyPro.setDead();
                        exs.add(new SmallExplosion(gameProps, enemyPro.getPoint().x, enemyPro.getPoint().y, frame));
                    }
                    //Check enemy projectile & player projectile collision
                    if(!pros.isEmpty()){
                        for(PlayerProjectile playerPro: pros){
                            if(playerPro.enemyProCollision(enemyPro)){
                                score.increment(enemyPro);
                                playerPro.setDead();
                                enemyPro.setDead();
                                exs.add(new SmallExplosion(gameProps, enemyPro.getPoint().x, enemyPro.getPoint().y, frame));
                            }
                        }
                    }
                    enemyPro.move(true);
                    //Check if the enemy projectile is out of bound
                    enemyPro.outOfBound(windowHeight);
                }
                //Remove any enemy projectiles that is either out of bound or collide
                for (int i = ((ShootingEnemy) enemy).getEnemyPro().size() - 1; i >= 0; i--) {
                    if (!((ShootingEnemy) enemy).getEnemyPro().get(i).getAlive()) {
                        ((ShootingEnemy) enemy).getEnemyPro().remove(i);
                    }
                }
            }
        }
        //Remove any dead enemies
        for (int i = enemies.size() - 1; i >= 0; i--) {
            if (enemies.get(i).getAppearWave() == wave.getCurrentWave() &&
                    enemies.get(i).getHasAlived() &&
                    !enemies.get(i).getAlive()) {
                enemies.remove(i);
            }
        }

        //Projectiles
        if(input.wasPressed(Keys.SPACE) && player.shootAllow(frame) && !pause){
            pros.add(new PlayerProjectile(gameProps, player.getPoint().x, player.getPoint().y, speed));
            player.setCountDown(frame);
        }
        //Remove any dead player projectiles
        for (int i = pros.size() - 1; i >= 0; i--) {
            if (!pros.get(i).getAlive() && !pros.isEmpty()) {
                pros.remove(i);
            }
        }
        for(PlayerProjectile pro: pros){
            if(pros.isEmpty()){
                break;
            }
            pro.appear();
            if(!pause){
                pro.outOfBound();
                pro.move(false);
            }
        }

        //Displayed texts(including life icon)
        //Lives
        for(int i = 0; i < lives.getLives(); i++){
            lives.getDrawing().draw(lives.getDrawing().getImage(),
                    new Position(lives.getDrawing().getPos().getPosX() +  + i*lives.getLivesGap(),
                            lives.getDrawing().getPos().getPosY()),
                    false);
        }
        //Scores
        score.writeScoreText(gameProps);
        score.getDrawing().draw(score.getDrawing().getText(), score.getDrawing().getTextFont(), score.getDrawing().getPos());
        //Waves
        wave.writeWaveText(gameProps);
        wave.getDrawing().draw(wave.getDrawing().getText(), wave.getDrawing().getTextFont(), wave.getDrawing().getPos());
        //Draw pause screen texts
        if(pause){
            pauseScreen.update(gameProps, input);
        }
        //Frames
        if(!pause){
            if(timeScale < 0){
                frameBuffer.buffer(timeScale);
                if(frameBuffer.release()){
                    frame++;
                }
            }
            else if(timeScale > 0){
                frame = frame + timeScale;
            }
        }
        //Check if wave is completed
        if(wave.checkWaveComplete(enemies, powerups)){
            wave.waveIncrement();
            if(wave.getCurrentWave() == wave.getTotalWaves()){
                wave.setGameFinished();
            }
            score.increment(wave);
            player.setCountDown(-player.getShootCd());
            for(Explosion ex: exs){
                ex.setAppearDuration(ex.getAppearFrame()+ex.getAppearDuration()-frame);
                ex.setAppearFrame(0);
            }
            for(Powerups pow: powerups){
                if(pow.getActivate()){
                    pow.setDuration(pow.getActivateFrame()+pow.getDuration()-frame);
                    pow.setActivateFrame(0);
                }
            }
            frame = 0;
        }
        //Check if there are still lives
        if(lives.checkNoLives()){
            enemies.clear();
            pros.clear();
            powerups.clear();
            exs.clear();
        }
    }
}
