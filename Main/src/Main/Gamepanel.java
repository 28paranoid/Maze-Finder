package Main;

import Entity.NPC_Oldman;
import Entity.Player;
import object.Superobject;
import tile.TileManager;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

import java.io.IOException;


public class Gamepanel extends JPanel implements Runnable {
    BufferedImage backgroundImage;

    final int orginaltilesize=16;// 16*16 tile
    final int scale=3;
    public final int tilezise=orginaltilesize*scale; //48*48 tile
    final int maxScreenCol=16;
    final int maxScreenRow=12;

    public final int Width=tilezise*maxScreenCol; //768
   public  final int Height=tilezise*maxScreenRow;// 576

    KeyHandler KeyH=new KeyHandler(this);
    Thread gamethread;

    //sound

    Sound music = new Sound();
    Sound SE=new Sound();

    public CollisionChecker cChecker=new CollisionChecker(this);
    public AssetSetter aSetter=new AssetSetter(this);
    public UI ui=new UI(this);

    //

    //Worlsetting
    public final int maxWorldCol=100;
    public final int maxWorldRow=100;



    //FPS
    int FPS=60;

    //Entity and object
    public Player player=new Player(this,KeyH);
    TileManager tileManager=new TileManager(this);

    public Superobject obj[]=new Superobject[20];//10 different object
    public NPC_Oldman npc[]=new NPC_Oldman[20];


    public Gamepanel(){
        try {
            backgroundImage =ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/background.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.setPreferredSize(new Dimension(Width,Height));


        this.setDoubleBuffered(true);
        this.addKeyListener(KeyH);
        this.setFocusable(true);

    }

    public void setupGame(){
        aSetter.setObjects();
        aSetter.setNPC();

        //pass index number to play music
       playMusic(0);
    }
    public void startGameThread(){
        gamethread = new Thread(this);
        gamethread.start();
    }

    @Override
    public void run() {
        double drawInterval= (double) 1000000000 /FPS;
        double nextDrawTime=System.nanoTime()+drawInterval;

        while (gamethread!=null){
            update();
            repaint();
            try {
                double remainingTime=nextDrawTime -System.nanoTime();
                remainingTime = remainingTime/1000000;
                if(remainingTime <0){
                    remainingTime=0;
                }
                Thread.sleep((long)remainingTime);// ~60 FPS
                nextDrawTime+=drawInterval;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

    }
    public void update(){
        player.update();
        for (int i = 0; i < npc.length; i++) {
            if (npc[i] != null) {
                npc[i].update();
            }
        }



    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        Graphics2D g2=(Graphics2D)g;
        //tile
        tileManager.draw(g2);



        //object
        for(int i=0;i<obj.length;i++){
            if(obj[i]!=null){
                obj[i].draw(g2,this);
            }
        }
        //NPC
        for(int i=0;i<npc.length;i++){
            if(npc[i]!=null){
                npc[i].draw(g2);
            }
        }
        //player
        player.draw(g2);
        ui.draw(g2);

        g2.dispose();


    }
    public void playMusic(int i){
        music.setFile(i);
        music.play();
        music.loop();

    }
    public void stopMusic(){
        music.stop();
    }
    public void playsoundEffect(int i){
        SE.setFile(i);
        SE.play();
    }
}
