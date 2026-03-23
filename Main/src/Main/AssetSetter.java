package Main;

import Entity.NPC_Oldman;
import object.Door;
import object.OBJ_Chest;
import object.OBJ_Key;

import java.util.Random;

public class AssetSetter {
    Random rand = new Random();
    Gamepanel gp;
    public AssetSetter(Gamepanel gp){
        this.gp=gp;
    }
    public void setObjects(){
        gp.obj[0]=new OBJ_Key();
        gp.obj[0].worldX=45*gp.tilezise;//where to put the object
        gp.obj[0].worldY=6*gp.tilezise;

        gp.obj[1]=new OBJ_Chest();
        gp.obj[1].worldX=23*gp.tilezise;//where to put the object
        gp.obj[1].worldY=69*gp.tilezise;

        gp.obj[2]=new Door();
        gp.obj[2].worldX=23*gp.tilezise;
        gp.obj[2].worldY=71*gp.tilezise;


        gp.obj[4]=new Door();
        gp.obj[4].worldX=24*gp.tilezise;
        gp.obj[4].worldY=71*gp.tilezise;

        gp.obj[5]=new OBJ_Key();
        gp.obj[5].worldX=getRandomTileX()*gp.tilezise;//where to put the object
        gp.obj[5].worldY=getRandomTileX()*gp.tilezise;


    }
    private int getRandomTileX() {
        return rand.nextInt(gp.maxWorldCol); // assuming maxWorldCol defines the width in tiles
    }
    public void setNPC(){
        gp.npc[0]=new NPC_Oldman(gp);

        gp.npc[0].worldx=gp.tilezise*21;
        gp.npc[0].worldy=gp.tilezise*21;
    }

}
