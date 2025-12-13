package com.ark.nimonscooked.Renderer;

import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;

public class SpriteManager {
    private static final Map<String, Image> textures = new HashMap<>();
    private static final String IMAGE_PATH = "/images/";

    public static Image getItemImage(String imageName) {
        if (imageName == null || imageName.isEmpty()) return null;

        if (!textures.containsKey(imageName)) {
            try {
                String path = IMAGE_PATH + imageName + ".png";
                var stream = SpriteManager.class.getResourceAsStream(path);
                if (stream == null) {
                    return null;
                }
                Image img = new Image(stream);
                textures.put(imageName, img);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return textures.get(imageName);
    }

    public static Image getUIImage(String uiName){
        if(uiName == null) return null;
        if(!textures.containsKey(uiName)){
            try{
                String path = IMAGE_PATH + "ui_"+uiName+".png";
                Image img = new Image(SpriteManager.class.getResourceAsStream(path));
                textures.put(uiName, img);
            } catch (Exception e){
                textures.put(uiName, new Image(SpriteManager.class.getResourceAsStream(IMAGE_PATH+"fallback.png")));
            }
        }
        return textures.get(uiName);
    }

}
