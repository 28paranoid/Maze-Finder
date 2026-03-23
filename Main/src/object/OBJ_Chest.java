package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJ_Chest extends Superobject{
    public OBJ_Chest(){
        name="chest";
        try{
            image= ImageIO.read(getClass().getResourceAsStream("/res/Player/object/Tresurebox.png"));

        }catch(IOException e){
            e.printStackTrace();

        }
    }
}
