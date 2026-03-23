package tile;

import Main.Gamepanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;

public class TileManager {
    Gamepanel gp;
    public Tile[] tile;
    public int mapTileNum[][];
    String map="/res/Player/Map01.txt";

    public TileManager(Gamepanel gp){
        this.gp=gp;
        tile=new Tile[38];
        mapTileNum=new int[gp.maxWorldCol][gp.maxWorldRow];
        getTileImage();
        loadmap();



    }
    public void getTileImage(){
        try{
            //tile[0]=new Tile();
            //tile[0].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/Tree.png"));

            tile[1]=new Tile();
            tile[1].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/Tree.png"));
            tile[1].collision=true;


            tile[2]=new Tile();
            tile[2].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/Grass.png"));


            tile[3]=new Tile();
            tile[3].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/Water.png"));
            tile[3].collision=true;

            tile[4]=new Tile();
            tile[4].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/Path.png"));


            tile[5]=new Tile();
            tile[5].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/AMwall.png"));
            tile[5].collision=true;

            tile[6]=new Tile();
            tile[6].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/wood.png"));

            tile[7]=new Tile();
            tile[7].image= ImageIO.read(getClass().getResourceAsStream("/res/Player/tileset/red tile.png"));




        }catch (Exception e){
            System.out.println("Image not found");;
        }

    }
    public void loadmap() {
        try {
            InputStream is = getClass().getResourceAsStream(map);
            BufferedReader br = new BufferedReader(new java.io.InputStreamReader(is));

            int row = 0;

            while (row < gp.maxWorldRow) {
                String line = br.readLine();
                if (line == null) break;

                String[] numbers = line.trim().split("\\s+");

                for (int col = 0; col < gp.maxWorldCol && col < numbers.length; col++) {
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[col][row] = num;
                }

                row++;
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {
            int tileNum = mapTileNum[worldCol][worldRow];

            // Check if the tileNum is valid and prevent NullPointerException
            if (tileNum >= 1 && tileNum < tile.length && tile[tileNum] != null) {

                int worldX = worldCol * gp.tilezise;
                int worldY = worldRow * gp.tilezise;
                int screenX = worldX - gp.player.worldx + gp.player.screenx;
                int screenY = worldY - gp.player.worldy + gp.player.screeny;

                // Only draw if within screen bounds
                if (worldX + gp.tilezise > gp.player.worldx - gp.player.screenx &&
                        worldX - gp.tilezise < gp.player.worldx + gp.player.screenx &&
                        worldY + gp.tilezise > gp.player.worldy - gp.player.screeny &&
                        worldY - gp.tilezise < gp.player.worldy + gp.player.screeny) {

                    g2.drawImage(tile[tileNum].image, screenX, screenY, gp.tilezise, gp.tilezise, null);
                }
            }

            worldCol++;
            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
