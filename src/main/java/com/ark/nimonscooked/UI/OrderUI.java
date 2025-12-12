package com.ark.nimonscooked.UI;

import com.ark.nimonscooked.Game.Order.Order;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Vector;
import com.ark.nimonscooked.World.WorldManager;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

public class OrderUI extends UIElement {
    static Position lastPosition = new Position(0,40);
    final static double WIDTH = 100;

    private Order order;
    public OrderUI(Order order){
        this.order = order;
    }
    double subtitleSize = 15;
    double titleSize = 20;
    double p = 2;
    @Override
    public void render(GraphicsContext gc) {

        gc.setFill(Color.WHITE);
        gc.setStroke(Color.GRAY);
        gc.fillRect(lastPosition.x, lastPosition.y-titleSize+3*p, WIDTH, titleSize);
        gc.setFill(Color.BLACK);
        gc.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, titleSize));
        double height = titleSize;
        gc.fillText(order.getRecipe().getName(), lastPosition.x+p, lastPosition.y+p, WIDTH-2*p);

        List<Ingredient> ingredients = order.getRecipe().getIngredients();
        gc.setFont(Font.font("Arial", FontWeight.NORMAL, subtitleSize));

        Vector ingredientPosition = new Vector(lastPosition.x+p, lastPosition.y+p+ titleSize);
        for(Ingredient ingredient : ingredients){
            gc.setFill(Color.WHITE);
            gc.setStroke(Color.GRAY);
            gc.fillRect(ingredientPosition.x-p, ingredientPosition.y-titleSize+3*p, WIDTH, subtitleSize+p);
            gc.setFill(Color.BLACK);
            gc.fillText(ingredient.getUIString(), ingredientPosition.x, ingredientPosition.y, WIDTH-2*p);
            ingredientPosition.add(new Vector(0, subtitleSize +p));
            height += subtitleSize+p;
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
