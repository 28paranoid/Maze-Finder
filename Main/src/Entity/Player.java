package Entity;
import Main.Gamepanel;
import Main.KeyHandler;

import javax.imageio.ImageIO;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;


public class Player extends Entity{

    Gamepanel gp;
    KeyHandler KeyH;
    public final int screenx;
    public final int screeny;
    public int hasKey=0;


    public Player(Gamepanel gp,KeyHandler KeyH){
        super(gp);
        this.gp=gp;
        this.KeyH=KeyH;
        screenx=gp.Width/2-gp.tilezise/2;
        screeny=gp.Height/2-gp.tilezise/2;

        solidArea=new Rectangle(8,16,32,32);
        solidAreaDefaultX=solidArea.x;
        solidAreaDefaultY=solidArea.y;


        setDefualtvalues();
        getPlayerImage();


    }
    public void setDefualtvalues(){


        gp.ui.showmessage("Hello player!. Find the treasure!!");
        //player position on world map
        worldx=300;
        worldy=300;
        speed=4;
        direction="down";
    }
    public void getPlayerImage() {
        try {

            up1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/up1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/up2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/down2.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/down3.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/left1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/left2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/right1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/right2.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    public void update(){

        if(KeyH.up==true ||KeyH.down==true ||KeyH.left==true||KeyH.right==true) {
            if(KeyH.up){
                direction="up";
            } else if (KeyH.down) {
                direction="down";

            } else if (KeyH.left) {
                direction="left";

            } else if (KeyH.right) {
                direction="right";

            }
            //check tile collision
            collisionOn=false;
            gp.cChecker.checkTile(this);
            //check object collision
            int objindex=gp.cChecker.checkObject(this,true);
            pickupobject(objindex);
            //check NPC Collision
            int npcindex=gp.cChecker.checkNPC(this,gp.npc);
            interactNPC(npcindex);




            //if collision if false,player can move
            if(collisionOn==false){
                switch (direction){
                    case "up":
                        worldy-=speed;
                        break;
                    case "down":
                        worldy+=speed;
                        break;
                    case "left":
                        worldx-=speed;
                        break;
                    case "right":
                        worldx+=speed;
                        break;

                }
            }

            spritecounter++;
            if(spritecounter > 12){
                if(spriteNum == 1){
                    spriteNum=2;
                } else if (spriteNum==2) {
                    spriteNum=1;

                }
                spritecounter=0;
            }
        }

    }
    public void pickupobject(int i){
        if(i!= 999){
            String objectName=gp.obj[i].name;
            switch(objectName){
                case "sword":
                    gp.playsoundEffect(1);
                    hasKey++;
                    gp.obj[i]=null;
                    gp.ui.showmessage("You got a key!");

                    break;
                case"chest":
                    gp.ui.gamefinished = true;
                    gp.obj[i]=null;
                    gp.stopMusic();
                    gp.playsoundEffect(6);
                    break;
                case "Door":

                    if(hasKey>=2){
                        for (int j = 0; j < gp.obj.length; j++) {
                            if (gp.obj[j] != null && gp.obj[j].name.equals("Door")) {
                                int tx = gp.obj[j].worldX / gp.tilezise;
                                int ty = gp.obj[j].worldY / gp.tilezise;

                                if ((tx == 23 && ty == 71) || (tx == 24 && ty == 71)) {
                                    gp.obj[j] = null;
                                }
                            }
                        }
                        gp.playsoundEffect(5);
                        hasKey--;
                    }else{
                        gp.ui.showmessage("You need two key!, The door is locked");
                    }

                    break;


            }
        }


    }
    public void interactNPC(int i){
        if(i!=999){



        }
    }


    public void draw(Graphics2D g2){

        BufferedImage image=null;
        switch (direction){
            case "up":
                if(spriteNum==1){
                    image=up1;

                }
                if(spriteNum==2){
                    image=up2;
                }
                break;
            case "down":
                if(spriteNum==1){
                    image=down1;

                }
                if(spriteNum==2){
                    image=down2;
                }
                break;
            case "left":
                if(spriteNum==1){
                    image=left1;

                }
                if(spriteNum==2){
                    image=left2;
                }
                break;
            case "right":
                if(spriteNum==1){
                    image=right1;

                }
                if(spriteNum==2){
                    image=right2;
                }
                break;
        }

        g2.drawImage(image, screenx, screeny, gp.tilezise,gp.tilezise, null);




        }

    }



