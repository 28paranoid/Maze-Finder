package Main;

import Entity.Entity;

public class CollisionChecker {
    Gamepanel gp;
    public CollisionChecker(Gamepanel gp){
        this.gp=gp;

    }
    public void checkTile(Entity entity){
        int entityLeftWorldX=entity.worldx+entity.solidArea.x;
        int entityRightWorldX=entity.worldx+entity.solidArea.x+entity.solidArea.width;
        int entityTopWorldY=entity.worldy+entity.solidArea.y;
        int entityBottomWorldY=entity.worldy+entity.solidArea.y+entity.solidArea.height;

int entityLeftCol=entityLeftWorldX/gp.tilezise;
int entityRightCol=entityRightWorldX/gp.tilezise;
int entityTopRow=entityTopWorldY/gp.tilezise;
int entityBottomRow=entityBottomWorldY/gp.tilezise;
if (gp.tileManager == null || gp.tileManager.tile == null) {
    return;
}

        int tileNum1,tileNum2;

        switch(entity.direction){
            case "up":
                entityTopRow=(entityTopWorldY-entity.speed)/gp.tilezise;
                tileNum1=gp.tileManager.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2=gp.tileManager.mapTileNum[entityRightCol][entityTopRow];
if((tileNum1 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum1] != null && gp.tileManager.tile[tileNum1].collision)
   || (tileNum2 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum2] != null && gp.tileManager.tile[tileNum2].collision)) {
    entity.collisionOn=true;
                }
                break;
            case "down":
                entityBottomRow=(entityBottomWorldY+entity.speed)/gp.tilezise;
                tileNum1=gp.tileManager.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2=gp.tileManager.mapTileNum[entityRightCol][entityBottomRow];
if((tileNum1 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum1] != null && gp.tileManager.tile[tileNum1].collision)
   || (tileNum2 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum2] != null && gp.tileManager.tile[tileNum2].collision)) {
    entity.collisionOn=true;
                }
                break;
            case "left":
                entityLeftCol=(entityLeftWorldX-entity.speed)/gp.tilezise;
                tileNum1=gp.tileManager.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2=gp.tileManager.mapTileNum[entityLeftCol][entityBottomRow];
if((tileNum1 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum1] != null && gp.tileManager.tile[tileNum1].collision)
   || (tileNum2 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum2] != null && gp.tileManager.tile[tileNum2].collision)) {
    entity.collisionOn=true;
                }
                break;
            case "right":
                entityRightCol=(entityRightWorldX+entity.speed)/gp.tilezise;
                tileNum1=gp.tileManager.mapTileNum[entityRightCol][entityTopRow];
                tileNum2=gp.tileManager.mapTileNum[entityRightCol][entityBottomRow];
if((tileNum1 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum1] != null && gp.tileManager.tile[tileNum1].collision)
   || (tileNum2 < gp.tileManager.tile.length && gp.tileManager.tile[tileNum2] != null && gp.tileManager.tile[tileNum2].collision)) {
    entity.collisionOn=true;
                }
                break;


        }


    }
    public int checkObject(Entity entity,boolean player){
        int index=999;
        for(int i=0;i<gp.obj.length;i++){
            if(gp.obj[i]!=null){
                //get entity's solid Area
                entity.solidArea.x= entity.worldx + entity.solidArea.x;
                entity.solidArea.y= entity.worldy + entity.solidArea.y;
                //get the object's solid area position
                gp.obj[i].solidArea.x=gp.obj[i].worldX+gp.obj[i].solidArea.x;
                gp.obj[i].solidArea.y=gp.obj[i].worldY+gp.obj[i].solidArea.y;

                switch(entity.direction){
                    case"up":
                        entity.solidArea.y-=entity.speed;
                        if(entity.solidArea.intersects(gp.obj[i].solidArea)){
                            if(gp.obj[i].collision==true){
                                entity.collisionOn=true;
                            }
                            if(player==true){
                                index=i;
                            }

                        }
                        break;
                    case"down":
                        entity.solidArea.y+=entity.speed;
                        if(entity.solidArea.intersects(gp.obj[i].solidArea)){
                            if(gp.obj[i].collision==true){
                                entity.collisionOn=true;
                            }
                            if(player==true){
                                index=i;
                            }

                        }
                        break;
                    case"left":
                        entity.solidArea.x-=entity.speed;
                        if(entity.solidArea.intersects(gp.obj[i].solidArea)){
                            if(gp.obj[i].collision==true){
                                entity.collisionOn=true;
                            }
                            if(player==true){
                                index=i;
                            }

                        }
                        break;
                    case"right":
                        entity.solidArea.x+=entity.speed;
                        if(entity.solidArea.intersects(gp.obj[i].solidArea)){
                            if(gp.obj[i].collision==true){
                                entity.collisionOn=true;
                            }
                            if(player==true){
                                index=i;
                            }

                        }
                        break;
                }
                entity.solidArea.x=entity.solidAreaDefaultX;
                entity.solidArea.y=entity.solidAreaDefaultY;
                gp.obj[i].solidArea.x=gp.obj[i].solidAreaDefaultX;
                gp.obj[i].solidArea.y=gp.obj[i].solidAreaDefaultY;


            }
        }
        return index;

    }
    //NPC Checker
    public int checkNPC(Entity entity, Entity[] target) {
        int index = 999;

        for (int i = 0; i < target.length; i++) {
            if (target[i] != null) {
                // Get solid area positions
                entity.solidArea.x = entity.worldx + entity.solidArea.x;
                entity.solidArea.y = entity.worldy + entity.solidArea.y;

                target[i].solidArea.x = target[i].worldx + target[i].solidArea.x;
                target[i].solidArea.y = target[i].worldy + target[i].solidArea.y;

                switch (entity.direction) {
                    case "up":
                        entity.solidArea.y -= entity.speed;
                        if (entity.solidArea.intersects(target[i].solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }
                        break;
                    case "down":
                        entity.solidArea.y += entity.speed;
                        if (entity.solidArea.intersects(target[i].solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }
                        break;
                    case "left":
                        entity.solidArea.x -= entity.speed;
                        if (entity.solidArea.intersects(target[i].solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }
                        break;
                    case "right":
                        entity.solidArea.x += entity.speed;
                        if (entity.solidArea.intersects(target[i].solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }
                        break;
                }

                // Reset solid areas
                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;

                target[i].solidArea.x = target[i].solidAreaDefaultX;
                target[i].solidArea.y = target[i].solidAreaDefaultY;
            }
        }

        return index;
    }
    public void chheckplayer(Entity entity){
        // Get solid area positions
        entity.solidArea.x = entity.worldx + entity.solidArea.x;
        entity.solidArea.y = entity.worldy + entity.solidArea.y;

        gp.player.solidArea.x = gp.player.worldx + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldy + gp.player.solidArea.y;

        switch (entity.direction) {
            case "up":
                entity.solidArea.y -= entity.speed;
                if (entity.solidArea.intersects(gp.player.solidArea)) {
                    entity.collisionOn = true;

                }
                break;
            case "down":
                entity.solidArea.y += entity.speed;
                if (entity.solidArea.intersects(gp.player.solidArea)) {
                    entity.collisionOn = true;

                }
                break;
            case "left":
                entity.solidArea.x -= entity.speed;
                if (entity.solidArea.intersects(gp.player.solidArea)) {
                    entity.collisionOn = true;

                }
                break;
            case "right":
                entity.solidArea.x += entity.speed;
                if (entity.solidArea.intersects(gp.player.solidArea)) {
                    entity.collisionOn = true;

                }
                break;
        }

        // Reset solid areas
        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;

        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;


    }


}
