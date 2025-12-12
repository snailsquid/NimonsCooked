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

}
