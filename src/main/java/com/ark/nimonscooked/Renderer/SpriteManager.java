package com.ark.nimonscooked.Renderer;

import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;

public class SpriteManager {
    private static final Map<String, Image> textures = new HashMap<>();
    private static final String IMAGE_PATH = "/images/";

    public static Image getItemImage(String itemName) {
        if (itemName == null) return null;

        if (!textures.containsKey(itemName)) {
            try {
                String path = IMAGE_PATH + itemName + ".png";
                Image img = new Image(SpriteManager.class.getResourceAsStream(path));
                textures.put(itemName, img);
            } catch (Exception e) {
//                System.err.println("Gagal memuat gambar untuk item: " + itemName + ". Pastikan file ada di resources/images/" + itemName + ".png");
                textures.put(itemName, new Image(SpriteManager.class.getResourceAsStream(IMAGE_PATH+"fallback.png")));
            }
        }
        return textures.get(itemName);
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
