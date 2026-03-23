package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJ_Key extends Superobject{
    public OBJ_Key(){
        name="sword";
        try{
            image= ImageIO.read(getClass().getResourceAsStream("/res/Player/Key" + ".png"));



        }catch(IOException e){
            e.printStackTrace();

        }
    }
}
