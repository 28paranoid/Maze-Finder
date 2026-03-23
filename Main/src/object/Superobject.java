package object;

import Main.Gamepanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Superobject {
    public BufferedImage image;
    public String name;
    public boolean collision=false;
    public int worldX,worldY;
    public Rectangle solidArea=new Rectangle(0,0,48,48);
    public int solidAreaDefaultX=0;
    public int solidAreaDefaultY=0;

    public void draw(Graphics2D g2, Gamepanel gp){
        int screenx=worldX-gp.player.worldx +gp.player.screenx;
        int screeny=worldY-gp.player.worldy +gp.player.screeny;

        g2.drawImage(image,screenx,screeny,gp.tilezise,gp.tilezise,null);


    }
}

