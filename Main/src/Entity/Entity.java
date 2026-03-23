package Entity;

import Main.Gamepanel;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Entity {
    Gamepanel gp;
    public int worldx,worldy;
    public int speed=4;
    public BufferedImage up1,up2,down1,down2,left1,left2,right1,right2;
    public String direction;
    public int spritecounter=0;
    public int spriteNum=1;
    public Rectangle solidArea=new Rectangle(0,0,48,48);
    public int solidAreaDefaultX,solidAreaDefaultY;

    public boolean collisionOn =false;
    public Entity(Gamepanel gp){
        this.gp=gp;

    }

}
