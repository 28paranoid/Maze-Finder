package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Door extends Superobject {
    public Door(){
        name="Door";
        try{
            image= ImageIO.read(getClass().getResourceAsStream("/res/Player/object/door.png"));



        }catch(IOException e){
            e.printStackTrace();

        }
        collision=true;
    }
}


