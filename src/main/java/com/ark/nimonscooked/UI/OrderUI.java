package com.ark.nimonscooked.UI;

import com.ark.nimonscooked.Game.Order.Order;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Vector;
import com.ark.nimonscooked.World.WorldManager;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.nio.channels.spi.SelectorProvider;
import java.util.List;

public class OrderUI extends UIElement {
    static Position lastPosition = new Position(0,40);
    final static double WIDTH = 100;

    private Order order;
    public OrderUI(Order order){
        this.order = order;
    }
    double subtitleSize = 10;
    double titleSize = 18;
    double p = 4;
    @Override
    public void render(GraphicsContext gc) {

        double height = WIDTH*1.38;

        Image image = SpriteManager.getUIImage("order");
        gc.setImageSmoothing(false);
        gc.drawImage(image, lastPosition.x, lastPosition.y, WIDTH, height);
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFill(Color.BLACK);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, titleSize));
        gc.fillText(order.getRecipe().getName(), lastPosition.x+3*p, lastPosition.y+p+titleSize+4*p, WIDTH-5*p);

        List<Ingredient> ingredients = order.getRecipe().getIngredients();
        gc.setFont(Font.font("Arial", FontWeight.NORMAL, subtitleSize));
//
        Vector ingredientPosition = new Vector(lastPosition.x+3*p, lastPosition.y+p+subtitleSize+titleSize+5*p);
        for(Ingredient ingredient : ingredients){
            gc.setFill(Color.BLACK);
            gc.fillText(ingredient.getUIString(), ingredientPosition.x, ingredientPosition.y, WIDTH-2*p);
            ingredientPosition.add(new Vector(0, subtitleSize +p));
        }
        incrementPosition(new Vector(0, height+p*4));
    }
    public static void resetPosition(){
        lastPosition = new Position((int)GameRenderer.getTileSize()*RoundManager.getInstance().getActiveRound().getWorldManager().getCurrentWorld().getWIDTH(),20);
    }
    public static void incrementPosition(Vector increment){
        lastPosition.add(increment);
    }
}
