package Main;

import object.OBJ_Chest;
import object.OBJ_Key;

import java.awt.*;
import java.awt.image.BufferedImage;

public class UI {
    double playtime=0;
    public boolean gamefinished=false;

    //Handles on screen UI
    Gamepanel gp;
    public String currentDialogue="";
    Font arial_40,arial_80B;
    BufferedImage KeyImage;
    public boolean messageOn=false;
    public String message,message1="";
    int messageCounter=0;
    public UI(Gamepanel gp){
        this.gp=gp;
        arial_40 = new Font("arial",Font.PLAIN,20);
        arial_80B = new Font("arial",Font.BOLD,40);
        OBJ_Key key=new OBJ_Key();
        KeyImage=key.image;
    }
    public void showmessage(String text){
        message=text;
        messageOn=true;


    }
    public void startmessage(String text){
        message1=text;
    }
    private void drawShadowText(Graphics2D g, String text, int x, int y, Color mainColor, Color shadowColor) {
        g.setColor(shadowColor);
        g.drawString(text, x + 2, y + 2);
        g.setColor(mainColor);
        g.drawString(text, x, y);
    }

    public void draw(Graphics g2){
        Graphics2D g=(Graphics2D)g2;
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(arial_40);
        g.setColor(Color.white);

        g2.setFont(arial_40);
        g2.setColor(Color.white);

        if(gamefinished == true){
            String text;
            int textlength;
            int x;
            int y;

            text="You found the Treasure!!!";
            textlength=(int)g2.getFontMetrics().getStringBounds(text,g2).getWidth();
            x=gp.Width/2-textlength/2;
            y=gp.Height/2-(gp.tilezise*3);
            drawShadowText(g, text, x, y, Color.WHITE, Color.BLACK);

            g2.setFont(arial_80B);
            g2.setColor(Color.yellow);
            text="Congratulations!!!";
            textlength=(int)g2.getFontMetrics().getStringBounds(text,g2).getWidth();
            x=gp.Width/2-textlength/2;
            y=gp.Height/2+(gp.tilezise*3);
            drawShadowText(g, text, x, y, Color.YELLOW, Color.BLACK);

            gp.gamethread=null;

        }else{
            //Time
            playtime+=(double)1/60;
            g2.drawString("Time: "+playtime, gp.tilezise*10,65);


            g.setFont(arial_40);
            g.setColor(Color.white);
            g.drawImage(KeyImage,gp.tilezise/2,gp.tilezise/2,gp.tilezise,gp.tilezise,null);

            g.drawString("x = "+gp.player.hasKey,65,60);
            //Message
            if(messageOn==true){
                g.setFont(g.getFont().deriveFont(30f));
                // Draw semi-transparent background box
                g.setColor(new Color(0, 0, 0, 150));
                g.fillRoundRect(8, 58, 400, 40, 10, 10);
                g.setColor(Color.WHITE);
                drawShadowText(g, message, 10, 90, Color.white, Color.BLACK);

                drawShadowText(g, message1, 45*gp.tilezise, 6*gp.tilezise, Color.ORANGE, Color.BLACK);



                messageCounter++;
                if(messageCounter>100){
                    messageCounter=0;
                    messageOn=false;
                }

            }

        }


    }
}
