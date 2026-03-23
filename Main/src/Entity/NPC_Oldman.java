package Entity;

import Main.Gamepanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

public class NPC_Oldman extends Entity {
    private int actioncounter = 0;


    public NPC_Oldman(Gamepanel gp) {
        super(gp);
        direction = "down";
        speed = 1;
        getImage();



    }




        public void getImage () {
            try {

                up1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_up_1.png"));
                up2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_up_2.png"));
                down1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_down_1.png"));
                down2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_down_2.png"));
                left1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_left_1.png"));
                left2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_left_2.png"));
                right1 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_right_1.png"));
                right2 = ImageIO.read(getClass().getResourceAsStream("/res/Player/NPC/oldman_right_2.png"));

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        public void setDirection () {
            Random r = new Random();
            int i = r.nextInt(100);
            if (i <= 25) {
                direction = "up";
            }
            if (i > 25 && i <= 50) {
                direction = "down";
            }
            if (i > 50 && i <= 75) {
                direction = "left";
            }
            if (i > 75) {
                direction = "right";
            }
        }
        public void update () {
            actioncounter++;
            if (actioncounter == 120) {
                setDirection();
                actioncounter = 0;
            }

            collisionOn = false;
            gp.cChecker.checkTile(this);
            gp.cChecker.checkObject(this, false);// false since NPCs don't pick up items
            gp.cChecker.chheckplayer(this);

            if (!collisionOn) {
                switch (direction) {
                    case "up":
                        worldy -= speed;
                        break;
                    case "down":
                        worldy += speed;
                        break;
                    case "left":
                        worldx -= speed;
                        break;
                    case "right":
                        worldx += speed;
                        break;
                }
            }
        }
        public void draw (Graphics2D g2){
            BufferedImage image = null;

            switch (direction) {
                case "up":
                    image = up1;
                    break;
                case "down":
                    image = down1;
                    break;
                case "left":
                    image = left1;
                    break;
                case "right":
                    image = right1;
                    break;
            }

            int screenx = worldx - gp.player.worldx + gp.player.screenx;
            int screeny = worldy - gp.player.worldy + gp.player.screeny;

            g2.drawImage(image, screenx, screeny, gp.tilezise, gp.tilezise, null);
        }

    }



